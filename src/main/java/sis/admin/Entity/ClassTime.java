package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "EnrollDate")
@NoArgsConstructor
@AllArgsConstructor
public class ClassTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "enrollDate")
    private String enrollDate;

    @Column(name = "enrollEndDate")
    private String enrollEndDate;

    @Column(name = "enrollTeacher")
    private String enrollTeacher;

    @Column(name = "enrollDayType")
    private String enrollDayType;

    @Column(name = "enrollCourseName")
    private String enrollCourseName;

    @Column(name = "enrollMarkTemplate")
    private String enrollMarkTemplate;

    @Column(name = "enrollProg")
    private String enrollProg;

    @Column(name = "enrollCourse")
    private String enrollCourse;

    @Column(name = "enrollSemester")
    private String enrollSemester;

    @Column(name = "enrollDateProgCode")
    private String enrollDateProgCode;
}
