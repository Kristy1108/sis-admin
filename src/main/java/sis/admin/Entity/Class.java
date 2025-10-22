package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "class")
@NoArgsConstructor
@AllArgsConstructor
public class Class {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "classEnrollDateProgCode")
    private String classEnrollDateProgCode;

    @Column(name = "classCourse")
    private String classCourse;

    @Column(name = "classSemester")
    private String classSemester;

    @Column(name = "classCourseCode")
    private String classCourseCode;

    @Column(name = "classTeacherName")
    private String classTeacherName;

    @Column(name = "classProgram")
    private String classProgram;

    @Column(name = "classTime", length = 1000)
    private String classTime;

    @Column(name = "classStudents", length = 1000)
    private String classStudents;

    @Column(name = "classStudentsID", length = 1000)
    private String classStudentsID;

    @Column(name = "classIntake", length = 1000)
    private String classIntake;

    @Column(name = "classStartDate")
    private String classStartDate;

    @Column(name = "classEndDate")
    private String classEndDate;

    @Column(name = "classDayType")
    private String classDayType;

    @Column(name = "classMarkingTemplate")
    private String classMarkingTemplate;
}
