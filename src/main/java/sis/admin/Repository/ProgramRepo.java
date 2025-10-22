package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sis.admin.Entity.Program;

import java.util.List;

public interface ProgramRepo extends JpaRepository<Program,Integer> {

    @Query("SELECT e FROM Program e") // Fetch the full entity
    List<Program> findProgramInfo();

    @Query("SELECT p.programName FROM Program p WHERE p.programCode = :programCode")
    String findProgramNameByProgramCode(String programCode);

}
