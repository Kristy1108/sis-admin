package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sis.admin.Entity.AttendanceReport;

import java.util.List;

public interface AttendanceReportRepo extends JpaRepository<AttendanceReport,Long> {

    List<AttendanceReport> findByReportEnrollIDAndReportStatusOrderByIdDesc(String reportEnrollID, String reportStatus);

}
