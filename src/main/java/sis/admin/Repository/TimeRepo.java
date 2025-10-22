package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sis.admin.Entity.Time;

import java.util.List;

public interface TimeRepo extends JpaRepository<Time,Integer> {

    @Query("SELECT e.timeInfo FROM Time e")
    List<String> findTimeInfo();

}
