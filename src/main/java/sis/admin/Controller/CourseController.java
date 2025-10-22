package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.Course;
import sis.admin.Service.CourseService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/addCourse")
    public Course postCourseDetails(@RequestBody Course course)
    {
        return courseService.saveCourseDetails(course);
    }

    @GetMapping("/getCourseDetails")
    public List<Course> getCourseDetails()
    {
        return courseService.getAllCourseDetails();
    }

    @GetMapping("/getCourseByID/{id}")
    public Course fetchDetailsById(@PathVariable int id)
    {
        return courseService.getCourseDetailsById(id);
    }

    @PutMapping("/updateCourse/{id}")
    public Course updateCourseDetails(@PathVariable int id, @RequestBody Course course) {
        // Set the ID of the teacher object before updating
        course.setId(id);
        return courseService.updateCourseDetails(course);
    }

    @DeleteMapping("/deleteCourse/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return courseService.deleteCourseDetails(id);
    }

    @GetMapping("/progCourse")
    public ResponseEntity<List<String>> getAllCourseCodes() {
        List<String> courseCode = courseService.getAllCourseCodes();
        return ResponseEntity.ok().body(courseCode);
    }

    @GetMapping("/progCourseName")
    public ResponseEntity<List<String>> getAllCourseName() {
        List<String> courseName = courseService.getAllCourseName();
        return ResponseEntity.ok().body(courseName);
    }

    @GetMapping("/countCourse")
    public long countCourse() {
        return courseService.countCourse();
    }

    @GetMapping("/getcourseName/{courseCode}")
    public ResponseEntity<List<String>> getCourseNameByCourseCode(@PathVariable String courseCode) {
        List<String> courseName = courseService.getCourseNameByCourseCode(courseCode);
        return ResponseEntity.ok(courseName);
    }

    @GetMapping("/getcourseCode/{courseName}")
    public ResponseEntity<List<String>> getCourseCodeByCourseName(@PathVariable String courseName) {
        List<String> courseName1 = courseService.getCourseCodeByCourseName(courseName);
        return ResponseEntity.ok(courseName1);
    }

    @GetMapping("/getcourseCredit/{courseCode}")
    public ResponseEntity<List<String>> getCourseCreditByCourseCode(@PathVariable String courseCode) {
        List<String> courseName = courseService.getCourseCreditByCourseCode(courseCode);
        return ResponseEntity.ok(courseName);
    }

    @GetMapping("/getCourseCode/{progCode}")
    public ResponseEntity<List<String>> getCourseCodeByProgCode(@PathVariable String progCode) {
        List<String> courseCode = courseService.getCourseCodeByProgCode(progCode);
        return ResponseEntity.ok(courseCode);
    }
}
