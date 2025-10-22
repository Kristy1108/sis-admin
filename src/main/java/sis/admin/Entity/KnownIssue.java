package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "KnownIssue")
@NoArgsConstructor
@AllArgsConstructor
public class KnownIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "issueID", unique = true, nullable = false)
    private String issueID;

    @Column(name = "issueName")
    private String issueName;

    @Column(name = "issueDescription")
    private String issueDescription;

    @Column(name = "issueStatus")
    private String issueStatus;

    @Column(name = "issueMarkStatus")
    private String issueMarkStatus;

    @Column(name = "issueTeacher")
    private String issueTeacher;

    @Column(name = "pdfFileName")
    private String pdfFileName;

}
