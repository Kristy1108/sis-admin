package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "AttendanceReport")
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "reportDate")
    private String reportDate;

    @Column(name = "attendanceDate")
    private String attendanceDate;

    @Column(name = "reportTeacher")
    private String reportTeacher;

    @Column(name = "markStatus")
    private String markStatus;

    @Column(name = "reportEnrollID")
    private String reportEnrollID;

    @Column(name = "reportStatus")
    private String reportStatus;

}
