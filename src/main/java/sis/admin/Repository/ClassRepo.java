package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import sis.admin.Entity.Class;

import java.util.List;

public interface ClassRepo extends JpaRepository<Class, Long> {

    List<Class> findClassByClassEnrollDateProgCodeAndClassCourse(String classEnrollDateProgCode, String classCourseCode);

    @Query("SELECT GROUP_CONCAT(a.classStudents), GROUP_CONCAT(a.classStudentsID), GROUP_CONCAT(a.classIntake) FROM Class a WHERE a.classEnrollDateProgCode = :enrollDate AND a.classCourseCode = :courseCode")
    List<Object[]> findStudentNamesAndIDsByEnrollDateAndCourseCode(@Param("enrollDate") String enrollDate, @Param("courseCode") String courseCode);

    @Query("SELECT DISTINCT a.classCourseCode FROM Class a WHERE a.classEnrollDateProgCode = :enrollDate")
    List<String> findCourseCodeByEnrollDate(@Param("enrollDate") String enrollDate);

    @Modifying
    @Transactional
    @Query("UPDATE Class c SET c.classTime = :classTime WHERE c.id = :id")
    void updateClassTime(@Param("classTime") String classTime, @Param("id") Long id);

    @Query("SELECT c FROM Class c WHERE c.classStudentsID LIKE %:classStudentsID% AND c.classProgram LIKE %:classProgram%")
    List<Class> findByClassStudentsID(@Param("classStudentsID") String classStudentsID,
                                      @Param("classProgram") String classProgram);

    @Query("SELECT c FROM Class c WHERE c.classStudentsID LIKE %:classStudentsID%")
    List<Class> findByClassStudentsID(@Param("classStudentsID") String classStudentsID);

    @Query("SELECT DISTINCT c.classCourseCode FROM Class c WHERE c.classStudentsID LIKE %:classStudentsID%")
    List<String> findClassCourseCodeByClassStudentsID(@Param("classStudentsID") String classStudentsID);

    @Query("SELECT c FROM Class c WHERE c.classEnrollDateProgCode = :classEnrollDateProgCode")
    List<Class> findByClassEnrollDateProgCode(@Param("classEnrollDateProgCode") String classEnrollDateProgCode);

    @Query("SELECT c FROM Class c WHERE c.classEnrollDateProgCode = :classEnrollDateProgCode AND c.classSemester = :classSemester")
    List<Class> findByClassEnrollDateProgCodeAndClassSemester(
            @Param("classEnrollDateProgCode") String classEnrollDateProgCode,
            @Param("classSemester") String classSemester
    );

    @Query("SELECT DISTINCT c.classTeacherName FROM Class c WHERE c.classEnrollDateProgCode = :classEnrollDateProgCode")
    List<String> findTeacherNameByClassEnrollDateProgCode(@Param("classEnrollDateProgCode") String classEnrollDateProgCode);

}
