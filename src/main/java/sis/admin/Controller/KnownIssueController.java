package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sis.admin.Entity.KnownIssue;
import sis.admin.Service.KnownIssueService;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/knownIssue")
public class KnownIssueController {

    @Autowired
    private KnownIssueService attendanceReportService;

    @PostMapping(value = "/addKnownIssue", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<KnownIssue> addKnownIssue(
            @RequestParam("issueName") String issueName,
            @RequestParam("issueDescription") String issueDescription,
            @RequestParam("issueStatus") String issueStatus,
            @RequestParam(value = "issueMarkStatus", defaultValue = "Not Marked") String issueMarkStatus,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        try {
            // Create issue first
            KnownIssue issue = new KnownIssue();
            issue.setIssueName(issueName);
            issue.setIssueDescription(issueDescription);
            issue.setIssueStatus(issueStatus);
            issue.setIssueMarkStatus(issueMarkStatus);
            issue.setIssueTeacher(""); // Default

            // Save first to generate ID + issueID
            KnownIssue savedIssue = attendanceReportService.saveTimeDetails(issue);

            // If file uploaded, save PDF and update
            if (file != null && !file.isEmpty()) {
                attendanceReportService.uploadPDFFile(savedIssue.getId(), file);
            }

            return ResponseEntity.ok(savedIssue);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/getKnownIssueDetails")
    public List<KnownIssue> getTimeDetails()
    {
        return attendanceReportService.getAllTimeDetails();
    }

    @GetMapping("/getKnownIssueByID/{id}")
    public KnownIssue fetchDetailsById(@PathVariable int id)
    {
        return attendanceReportService.getTimeDetailsById(id);
    }

    @PutMapping(value = "/updateKnownIssue/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<KnownIssue> updateKnownIssueWithFile(
            @PathVariable int id,
            @RequestParam("issueName") String issueName,
            @RequestParam("issueDescription") String issueDescription,
            @RequestParam("issueStatus") String issueStatus,
            @RequestParam("issueMarkStatus") String issueMarkStatus,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        KnownIssue existingIssue = attendanceReportService.getTimeDetailsById(id);
        if (existingIssue == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existingIssue.setIssueName(issueName);
        existingIssue.setIssueDescription(issueDescription);
        existingIssue.setIssueStatus(issueStatus);
        existingIssue.setIssueMarkStatus(issueMarkStatus);

        attendanceReportService.updateTimeDetails(existingIssue);

        // Handle file upload if present
        if (file != null && !file.isEmpty()) {
            try {
                attendanceReportService.uploadPDFFile(id, file);
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }

        // 🔁 Reload from DB to return full object including updated pdfFileName
        KnownIssue updated = attendanceReportService.getTimeDetailsById(id);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/deleteKnownIssue/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return attendanceReportService.deleteClassTimeDetails(id);
    }

    @PutMapping("/markNotificationsAsRead/{teacher}")
    public ResponseEntity<?> markNotificationsAsRead(@PathVariable String teacher) {
        attendanceReportService.markAllNotificationsAsReadByTeacher(teacher);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getUnreadNotifications/{teacher}")
    public List<KnownIssue> getUnreadNotificationsByTeacher(@PathVariable String teacher) {
        return attendanceReportService.getUnreadNotificationsByTeacher(teacher);
    }

    @GetMapping("/downloadPDF/{fileName}")
    public ResponseEntity<Resource> downloadPDF(@PathVariable String fileName) throws IOException {
        String filePath = "uploads/pdfs/" + fileName;
        File file = new File(filePath);

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + fileName)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @DeleteMapping("/deletePDF/{id}")
    public ResponseEntity<String> deletePDF(@PathVariable int id) {
        boolean deleted = attendanceReportService.deletePDFById(id);

        if (deleted) {
            return ResponseEntity.ok("PDF deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("PDF not found or issue does not exist.");
        }
    }

    @GetMapping("/getKnownIssueStatusDetails")
    public List<KnownIssue> getKnownIssueStatusDetails() {
        return attendanceReportService.getAllIssuesWithNotMarkedStatus();
    }

    @PostMapping("/addKnownIssueStatus/{id}/{teacher}")
    public ResponseEntity<?> postKnownIssueStatus(@PathVariable int id, @PathVariable String teacher) {
        KnownIssue existing = attendanceReportService.getTimeDetailsById(id);

        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Original issue not found.");
        }

        // Create a copy of the existing issue with updated status and teacher
        KnownIssue newIssue = new KnownIssue();
        newIssue.setIssueID(existing.getIssueID());
        newIssue.setIssueName(existing.getIssueName());
        newIssue.setIssueDescription(existing.getIssueDescription());
        newIssue.setIssueStatus(existing.getIssueStatus());
        newIssue.setIssueMarkStatus("Marked");
        newIssue.setIssueTeacher(teacher);
        newIssue.setPdfFileName(existing.getPdfFileName());

        try {
            KnownIssue saved = attendanceReportService.saveKnownIssue(newIssue);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving issue: " + e.getMessage());
        }
    }

}
