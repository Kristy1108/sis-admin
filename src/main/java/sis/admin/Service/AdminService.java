package sis.admin.Service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import sis.admin.Entity.Admin;
import sis.admin.Repository.AdminRepo;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public Admin saveAdminDetails(Admin admin)
    {
        return adminRepo.save(admin);
    }

    public List<Admin> getAllAdminDetails()
    {
        return adminRepo.findAll();
    }

    public Admin getAdminDetailsById(int id)
    {
        return adminRepo.findById(id).orElse(null);
    }

    public Admin updateAdminDetails(Admin admin)
    {
        Admin updateAdmin = adminRepo.findById(admin.getId()).orElse(null);
        if(updateAdmin != null)
        {
            updateAdmin.setAdminUsername(admin.getAdminUsername());
            updateAdmin.setAdminPassword(admin.getAdminPassword());
            updateAdmin.setAdminPersonalEmail(admin.getAdminPersonalEmail());
            updateAdmin.setAdminCooperateEmail(admin.getAdminCooperateEmail());
            updateAdmin.setAdminRole(admin.getAdminRole());
            updateAdmin.setAdminJobTitle(admin.getAdminJobTitle());

            adminRepo.save(updateAdmin);
            return updateAdmin;
        }

        return null;
    }

    public String deleteAdminDetails(int id)
    {
        adminRepo.deleteById(id);
        return "deleted!" + id;
    }

    public long countEmployee() {
        return adminRepo.count();
    }
    public List<Object[]> findAdminInfoByUsername(String adminUsername) {
        return adminRepo.findUsernameAndPassword(adminUsername);
    }

    public Admin uploadFileByAdminUsername(String adminUsername, MultipartFile file) {
        try {
            Optional<Admin> adminOptional = adminRepo.findFirstByAdminUsername(adminUsername);
            Admin admin;
            if (adminOptional.isPresent()) {
                admin = adminOptional.get();
            } else {
                admin = new Admin();
                admin.setAdminUsername(adminUsername);
            }
            admin.setFileName(file.getOriginalFilename());
            admin.setContentType(file.getContentType());
            admin.setFileData(file.getBytes());

            return adminRepo.save(admin);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
    }

    public Optional<Admin> getFirstFileByTeacherUsername(String adminUsername) {
        return adminRepo.findFirstByAdminUsername(adminUsername);
    }

    public boolean verifyAdminCredentials(String username, String plaintextPassword) {
        Optional<Admin> adminOptional = adminRepo.findFirstByAdminUsername(username);
        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            String encryptedPassword = admin.getAdminPassword();
            String decryptedPassword = new String(Base64.getDecoder().decode(encryptedPassword));
            return decryptedPassword.equals(plaintextPassword);
        }
        return false;
    }

    @PostConstruct
    public void init() {
        if (adminRepo.findByAdminUsername("sbit").isEmpty()) {
            Admin defaultAdmin = new Admin();
            defaultAdmin.setAdminUsername("sbit");
            defaultAdmin.setAdminPassword("U2JpdEAxMjM=");
            defaultAdmin.setAdminRole("HR/Admin");
            defaultAdmin.setAdminJobTitle("Administrator");

            adminRepo.save(defaultAdmin);
        }
    }

    public Admin getAdminDetailsByUsername(String adminUsername) {
        Optional<Admin> admin = adminRepo.findByAdminUsername(adminUsername);
        return admin.orElse(null); // Return null if admin is not found
    }

    public Admin deleteAdminFileByUsername(String adminUsername) {
        Optional<Admin> adminOptional = adminRepo.findFirstByAdminUsername(adminUsername);
        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            admin.setFileName(null);
            admin.setContentType(null);
            admin.setFileData(null);
            return adminRepo.save(admin); // Save the changes
        }
        return null; // Return null if the admin is not found
    }

}
