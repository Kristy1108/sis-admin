package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Admin")
@NoArgsConstructor
@AllArgsConstructor
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "adminUsername")
    private String adminUsername;

    @Column(name = "adminPassword")
    private String adminPassword;

    @Column(name = "adminPersonalEmail")
    private String adminPersonalEmail;

    @Column(name = "adminCooperateEmail")
    private String adminCooperateEmail;

    @Column(name = "adminRole")
    private String adminRole;

    @Column(name = "adminJobTitle")
    private String adminJobTitle;

    @Column(name = "fileName")
    private String fileName;

    @Column(name = "contentType")
    private String contentType;

    @Lob
    @Column(name = "fileData", columnDefinition = "longblob")
    private byte[] fileData;
}
