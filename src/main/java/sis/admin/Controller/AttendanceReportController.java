package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.AttendanceReport;
import sis.admin.Service.AttendanceReportService;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/attendanceReport")
public class AttendanceReportController {

    @Autowired
    private AttendanceReportService attendanceReportService;

    @PostMapping("/addFeedback")
    public AttendanceReport postTimeDetails(@RequestBody AttendanceReport attendanceReport)
    {
        return attendanceReportService.saveTimeDetails(attendanceReport);
    }

    @GetMapping("/getFeedbackDetails")
    public List<AttendanceReport> getTimeDetails()
    {
        return attendanceReportService.getAllTimeDetails();
    }

    @GetMapping("/getFeedbackByID/{id}")
    public AttendanceReport fetchDetailsById(@PathVariable int id)
    {
        return attendanceReportService.getTimeDetailsById(id);
    }

    @PutMapping("/updateFeedback/{id}")
    public AttendanceReport updateTimeDetails(@PathVariable int id, @RequestBody AttendanceReport time) {
        time.setId(id);
        return attendanceReportService.updateTimeDetails(time);
    }

    @DeleteMapping("/deleteFeedback/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return attendanceReportService.deleteClassTimeDetails(id);
    }

    @PostMapping("/addReportAutoClean")
    public ResponseEntity<String> addReportWithLimit(@RequestBody AttendanceReport attendanceReport) {
        attendanceReportService.saveReportAndLimitToThree(attendanceReport);
        return ResponseEntity.ok("Report added successfully.");
    }


}
