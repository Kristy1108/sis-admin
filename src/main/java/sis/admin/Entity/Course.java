package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Course")
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "courseName")
    private String courseName;

    @Column(name = "courseCode")
    private String courseCode;

    @Column(name = "courseTeachingDay")
    private String courseTeachingDay;

    @Column(name = "courseRevisionDay")
    private String courseRevisionDay;

    @Column(name = "coursePresentationDay")
    private String coursePresentationDay;

    @Column(name = "courseExamDay")
    private String courseExamDay;

    @Column(name = "courseBufferDay")
    private String courseBufferDay;

    @Column(name = "courseTotalDay")
    private String courseTotalDay;

    @Column(name = "courseCredit")
    private String courseCredit;

    @Column(name = "progCode")
    private String progCode;
}
