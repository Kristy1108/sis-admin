package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sis.admin.Entity.Admin;
import sis.admin.Service.AdminService;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/addAdmin")
    public Admin postAdminDetails(@RequestBody Admin admin)
    {
        return adminService.saveAdminDetails(admin);
    }

    @GetMapping("/getAdminDetails")
    public List<Admin> getAdminDetails()
    {
        return adminService.getAllAdminDetails();
    }

    @GetMapping("/getAdminByID/{id}")
    public Admin fetchDetailsById(@PathVariable int id)
    {
        return adminService.getAdminDetailsById(id);
    }

    @PutMapping("/updateAdmin/{id}")
    public Admin updateAdminDetails(@PathVariable int id, @RequestBody Admin admin) {
        // Set the ID of the teacher object before updating
        admin.setId(id);
        return adminService.updateAdminDetails(admin);
    }

    @DeleteMapping("/deleteAdmin/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return adminService.deleteAdminDetails(id);
    }

    @GetMapping("/countAdmin")
    public long countEmployee() {
        return adminService.countEmployee();
    }

    @GetMapping("/admin-info/{adminUsername}")
    public ResponseEntity<List<Object[]>> getAdminInfoByUsername(@PathVariable String adminUsername) {
        List<Object[]> adminInfoList = adminService.findAdminInfoByUsername(adminUsername);
        if (adminInfoList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adminInfoList);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Admin admin) {
        boolean isValid = adminService.verifyAdminCredentials(admin.getAdminUsername(), admin.getAdminPassword());
        if (isValid) {
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(401).body("Incorrect credentials");
        }
    }

    @PostMapping("/adminAddFile/{adminUsername}")
    public ResponseEntity<String> uploadFileByAdminUsername(@PathVariable String adminUsername, @RequestParam("file") MultipartFile file) {
        try {
            Admin uploadedFile = adminService.uploadFileByAdminUsername(adminUsername, file);
            String message = "File uploaded successfully";
            HttpStatus httpStatus = HttpStatus.CREATED;
            return new ResponseEntity<>(message, httpStatus);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload file");
        }
    }

    @GetMapping("/adminDownload/{adminUsername}")
    public ResponseEntity<ByteArrayResource> downloadFileByTeacherUsername(@PathVariable String adminUsername) {
        Optional<Admin> optionalFile = adminService.getFirstFileByTeacherUsername(adminUsername);
        if (optionalFile.isPresent()) {
            Admin fileUpload = optionalFile.get();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(fileUpload.getContentType()));
            headers.setContentDisposition(ContentDisposition.attachment().filename(fileUpload.getFileName()).build());
            ByteArrayResource resource = new ByteArrayResource(fileUpload.getFileData());
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(fileUpload.getFileData().length)
                    .body(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/getAdminDetails/{adminUsername}")
    public ResponseEntity<Admin> getAdminDetails(@PathVariable String adminUsername) {
        Admin admin = adminService.getAdminDetailsByUsername(adminUsername);
        if (admin != null) {
            return new ResponseEntity<>(admin, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Return 404 if not found
        }
    }

    @PutMapping("/deleteAdminFile/{adminUsername}")
    public ResponseEntity<String> deleteAdminFile(@PathVariable String adminUsername) {
        Admin updatedAdmin = adminService.deleteAdminFileByUsername(adminUsername);
        if (updatedAdmin != null) {
            return ResponseEntity.ok("Profile picture deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
    }
}
