package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sis.admin.Entity.Course;

import java.util.List;

public interface CourseRepo extends JpaRepository<Course,Integer> {

    @Query("SELECT DISTINCT c.courseCode FROM Course c")
    List<String> findAllCourseCodes();

    @Query("SELECT DISTINCT c.courseName FROM Course c")
    List<String> findAllCourseNames();

    @Query("SELECT c.courseName FROM Course c WHERE c.courseCode = :courseCode")
    List<String> findCourseNameByCourseCode(@Param("courseCode") String courseCode);

    @Query("SELECT c.courseCode FROM Course c WHERE c.courseName = :courseName")
    List<String> findCourseCodeByCourseName(@Param("courseName") String courseName);

    @Query("SELECT c.courseCredit FROM Course c WHERE c.courseCode = :courseCode")
    List<String> findCourseCreditByCourseCode(@Param("courseCode") String courseCode);

    @Query("SELECT c.courseCode FROM Course c WHERE c.progCode = :progCode")
    List<String> findCourseCodeByProgCode(@Param("progCode") String progCode);

}
