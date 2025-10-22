package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sis.admin.Entity.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminRepo extends JpaRepository<Admin,Integer> {

    @Query("SELECT t.id, t.adminUsername, t.adminPassword, t.adminRole, t.adminJobTitle FROM Admin t WHERE t.adminUsername = :adminUsername")
    List<Object[]> findUsernameAndPassword(@Param("adminUsername") String adminUsername);

    Optional<Admin> findFirstByAdminUsername(String adminUsername);

    Optional<Admin> findByAdminUsername(String adminUsername);

}
