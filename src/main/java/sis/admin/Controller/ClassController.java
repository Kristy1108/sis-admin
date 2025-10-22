package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.Class;
import sis.admin.Service.ClassService;

import java.util.Arrays;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/class")
public class ClassController {

    @Autowired
    public ClassService classService;

    @PostMapping("/addClass")
    public Class postClassTimeDetails(@RequestBody Class classTime)
    {
        return classService.saveClassDetails(classTime);
    }

    @GetMapping("/getClassDetails")
    public List<Class> getClassTimeDetails()
    {
        return classService.getAllClassDetails();
    }

    @GetMapping("/getClassByID/{id}")
    public Class fetchDetailsById(@PathVariable long id)
    {
        return classService.getClassDetailsById(id);
    }

    @PutMapping("/updateClass/{id}")
    public Class updateClassTimeDetails(@PathVariable long id, @RequestBody Class classTime) {
        // Set the ID of the teacher object before updating
        classTime.setId(id);
        return classService.updateClassDetails(classTime);
    }

    @DeleteMapping("/deleteClass/{id}")
    public String deleteDetails(@PathVariable long id)
    {
        return classService.deleteClassDetails(id);
    }

    @GetMapping("/getClassStudents/{classEnrollDateProgCode}/{classCourse}")
    public List<Class> findByClassStudents(@PathVariable String classEnrollDateProgCode, @PathVariable String classCourse)
    {
        return classService.findByClassStudents(classEnrollDateProgCode, classCourse);
    }

    @GetMapping("/studentNames/{attendanceEnrollDate}/{attendanceCourse}")
    public ResponseEntity<List<String>> getStudentNamesByEnrollDateAndCourse(
            @PathVariable String attendanceEnrollDate,
            @PathVariable String attendanceCourse) {
        List<String> studentNamesAndIDs = classService.getStudentNamesAndIDsByEnrollDateAndCourseCode(attendanceEnrollDate, attendanceCourse);
        return ResponseEntity.ok(studentNamesAndIDs);
    }

    @GetMapping("/courseCode/{attendanceEnrollDate}")
    public ResponseEntity<List<String>> getCourseCodeByEnrollDate(
            @PathVariable String attendanceEnrollDate) {
        List<String> courseCodes = classService.getCouseCodeByEnrollDate(attendanceEnrollDate);
        return ResponseEntity.ok(courseCodes);
    }

    @PutMapping("/updateClassTime/{id}")
    public ResponseEntity<Void> updateClassTime(@PathVariable long id, @RequestBody String classTime) {
        classService.updateClassTime(id, classTime);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getStudentIDInfo/{classStudentsID}/{classProgram}")
    public List<Class> findByClassStudentsID(@PathVariable String classStudentsID,
                                             @PathVariable String classProgram) {
        return classService.findByClassStudentsID(classStudentsID, classProgram);
    }

    @GetMapping("/getStudentIDInfo/{classStudentsID}")
    public List<Class> findByClassStudentsID(@PathVariable String classStudentsID) {
        return classService.findByClassStudentsID(classStudentsID);
    }

    @GetMapping("/getClassByStudentIDs/{studentIDs}")
    public ResponseEntity<List<Class>> getClassByStudentIDs(@PathVariable String studentIDs) {
        // Split the comma-separated string into a List
        List<String> studentIDList = Arrays.stream(studentIDs.split(","))
                .map(String::trim)
                .toList();

        List<Class> classes = classService.findByMultipleStudentIDs(studentIDList);
        return ResponseEntity.ok(classes);
    }

    @GetMapping("/getClassCourseCode/{classStudentsID}")
    public ResponseEntity<List<String>> getClassCourseCodeByClassStudentsID(@PathVariable String classStudentsID) {
        List<String> classCourseCode = classService.getClassCourseCodeByClassStudentsID(classStudentsID);
        return ResponseEntity.ok().body(classCourseCode);
    }

    @GetMapping("/getClassInfo/{classEnrollDateProgCode}")
    public ResponseEntity<List<Class>> getClassInfoByEnrollDate(@PathVariable String classEnrollDateProgCode) {
        List<Class> classInfo = classService.getClassInfoByEnrollDate(classEnrollDateProgCode);
        return ResponseEntity.ok(classInfo);
    }

    @GetMapping("/getClassInfo/{classEnrollDateProgCode}/{classSemester}")
    public ResponseEntity<List<Class>> getClassInfoByEnrollDateAndClassSemester(@PathVariable String classEnrollDateProgCode, @PathVariable String classSemester) {
        List<Class> classInfo = classService.getClassInfoByEnrollDateAndClassSemester(classEnrollDateProgCode, classSemester);
        return ResponseEntity.ok(classInfo);
    }

    @GetMapping("/getTeacherName/{classEnrollDateProgCode}")
    public ResponseEntity<List<String>> getTeacherNameByEnrollDate(@PathVariable String classEnrollDateProgCode) {
        List<String> teacherNames = classService.getTeacherNameByClassEnrollDateProgCode(classEnrollDateProgCode);
        return ResponseEntity.ok(teacherNames);
    }

}
