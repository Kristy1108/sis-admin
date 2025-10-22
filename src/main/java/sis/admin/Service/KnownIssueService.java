package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import sis.admin.Entity.KnownIssue;
import sis.admin.Repository.KnownIssueRepo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class KnownIssueService {

    @Autowired
    private KnownIssueRepo attendanceReportRepo;

    public KnownIssue saveTimeDetails(KnownIssue attendanceReport) {
        // Get the latest issue by descending order of issueID
        List<KnownIssue> allIssues = attendanceReportRepo.findAll();

        String newIssueID = "0001"; // Default

        if (!allIssues.isEmpty()) {
            // Extract the max current issueID as integer
            int max = allIssues.stream()
                    .map(issue -> {
                        try {
                            return Integer.parseInt(issue.getIssueID());
                        } catch (NumberFormatException e) {
                            return 0;
                        }
                    })
                    .max(Integer::compareTo)
                    .orElse(0);

            int next = max + 1;
            newIssueID = String.format("%04d", next); // pads with 0s e.g., 0002
        }

        attendanceReport.setIssueID(newIssueID);
        return attendanceReportRepo.save(attendanceReport);
    }

    public List<KnownIssue> getAllTimeDetails()
    {
        return attendanceReportRepo.findAll();
    }

    public KnownIssue getTimeDetailsById(int id)
    {
        return attendanceReportRepo.findById(id).orElse(null);
    }

    public KnownIssue updateTimeDetails(KnownIssue attendanceReport)
    {
        KnownIssue updateTime = attendanceReportRepo.findById(attendanceReport.getId()).orElse(null);
        if(updateTime != null)
        {
            updateTime.setIssueName(attendanceReport.getIssueName());
            updateTime.setIssueDescription(attendanceReport.getIssueDescription());
            updateTime.setIssueStatus(attendanceReport.getIssueStatus());
            updateTime.setIssueMarkStatus(attendanceReport.getIssueMarkStatus());
            updateTime.setIssueTeacher(attendanceReport.getIssueTeacher());
            updateTime.setIssueID(attendanceReport.getIssueID());

            attendanceReportRepo.save(updateTime);
            return updateTime;
        }

        return null;
    }

    public String deleteClassTimeDetails(int id)
    {
        attendanceReportRepo.deleteById(id);
        return "deleted!" + id;
    }

    public void markAllNotificationsAsReadByTeacher(String teacher) {
        List<KnownIssue> unread = attendanceReportRepo.findByIssueMarkStatus("Not Marked");
        for (KnownIssue issue : unread) {
            issue.setIssueMarkStatus("Marked");
            issue.setIssueTeacher(teacher);
        }
        attendanceReportRepo.saveAll(unread);
    }

    public List<KnownIssue> getUnreadNotificationsByTeacher(String teacher) {
        return attendanceReportRepo.findByIssueMarkStatusAndIssueTeacherNot("Not Marked", teacher);
    }

    public KnownIssue uploadPDFFile(int id, MultipartFile file) throws IOException {
        KnownIssue issue = attendanceReportRepo.findById(id).orElse(null);

        if (issue != null && file != null && !file.isEmpty()) {
            String fileName = "issue_" + issue.getIssueID() + ".pdf";
            String uploadDir = "uploads/pdfs/";

            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            Path filePath = Paths.get(uploadDir + fileName);
            Files.write(filePath, file.getBytes());

            issue.setPdfFileName(fileName);
            attendanceReportRepo.save(issue);
        }

        return issue;
    }

    public boolean deletePDFById(int id) {
        KnownIssue issue = attendanceReportRepo.findById(id).orElse(null);

        if (issue != null && issue.getPdfFileName() != null) {
            File file = new File("uploads/pdfs/" + issue.getPdfFileName());

            if (file.exists()) {
                file.delete();
            }

            issue.setPdfFileName(null);
            attendanceReportRepo.save(issue);
            return true;
        }

        return false;
    }

    public List<KnownIssue> getAllIssuesWithNotMarkedStatus() {
        return attendanceReportRepo.findByIssueMarkStatus("Not Marked");
    }

    public KnownIssue saveKnownIssue(KnownIssue issue) {
        return attendanceReportRepo.save(issue); // returns the saved entity
    }

}
