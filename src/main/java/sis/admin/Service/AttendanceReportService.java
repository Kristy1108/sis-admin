package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.AttendanceReport;
import sis.admin.Repository.AttendanceReportRepo;

import java.util.List;

@Service
public class AttendanceReportService {

    @Autowired
    private AttendanceReportRepo attendanceReportRepo;

    public AttendanceReport saveTimeDetails(AttendanceReport attendanceReport)
    {
        return attendanceReportRepo.save(attendanceReport);
    }

    public List<AttendanceReport> getAllTimeDetails()
    {
        return attendanceReportRepo.findAll();
    }

    public AttendanceReport getTimeDetailsById(long id)
    {
        return attendanceReportRepo.findById(id).orElse(null);
    }

    public AttendanceReport updateTimeDetails(AttendanceReport attendanceReport)
    {
        AttendanceReport updateTime = attendanceReportRepo.findById(attendanceReport.getId()).orElse(null);
        if(updateTime != null)
        {
            updateTime.setReportDate(attendanceReport.getReportDate());
            updateTime.setReportStatus(attendanceReport.getReportStatus());
            updateTime.setReportEnrollID(attendanceReport.getReportEnrollID());
            updateTime.setAttendanceDate(attendanceReport.getAttendanceDate());
            updateTime.setMarkStatus(attendanceReport.getMarkStatus());
            updateTime.setReportTeacher(attendanceReport.getReportTeacher());

            attendanceReportRepo.save(updateTime);
            return updateTime;
        }

        return null;
    }

    public String deleteClassTimeDetails(long id)
    {
        attendanceReportRepo.deleteById(id);
        return "deleted!" + id;
    }

    public void saveReportAndLimitToThree(AttendanceReport newReport) {
        // Step 1: Save new report
        attendanceReportRepo.save(newReport);

        // Step 2: Get latest reports by enroll ID AND status (success or error)
        List<AttendanceReport> reports = attendanceReportRepo.findByReportEnrollIDAndReportStatusOrderByIdDesc(
                newReport.getReportEnrollID(),
                newReport.getReportStatus()
        );

        // Step 3: If more than 2 for that type, delete oldest
        if (reports.size() > 2) {
            List<AttendanceReport> toDelete = reports.subList(2, reports.size());
            attendanceReportRepo.deleteAll(toDelete);
        }
    }

}
