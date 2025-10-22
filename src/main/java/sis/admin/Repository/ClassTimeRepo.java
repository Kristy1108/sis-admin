package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sis.admin.Entity.ClassTime;

import java.util.List;

public interface ClassTimeRepo extends JpaRepository<ClassTime, Integer> {

    @Query("SELECT DISTINCT c.enrollDate FROM ClassTime c")
    List<String> findAllIntakeCodes();

    @Query("SELECT DISTINCT c.enrollDateProgCode FROM ClassTime c")
    List<String> findAllDateProgCodes();

    @Query("SELECT c.id FROM ClassTime c WHERE c.enrollDateProgCode = :enrollDateProgCode")
    Integer findIdByEnrollDateProgCode(@Param("enrollDateProgCode") String enrollDateProgCode);

    @Query("SELECT c FROM ClassTime c WHERE c.enrollDateProgCode = :enrollDateProgCode")
    List<ClassTime> findByEnrollDateProgCode(@Param("enrollDateProgCode") String enrollDateProgCode);
}