package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.ClassTime;
import sis.admin.Service.ClassTimeService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/classTime")
public class ClassTimeController {

    @Autowired
    private ClassTimeService classTimeService;

    @PostMapping("/addClassTime")
    public ClassTime postClassTimeDetails(@RequestBody ClassTime classTime) {
        return classTimeService.saveClassTimeDetails(classTime);
    }

    @GetMapping("/getClassTimeDetails")
    public List<ClassTime> getClassTimeDetails() {
        return classTimeService.getAllClassTimeDetails();
    }

    @GetMapping("/getClassTimeByID/{id}")
    public ClassTime fetchDetailsById(@PathVariable int id) {
        return classTimeService.getClassTimeDetailsById(id);
    }

    @PutMapping("/updateClassTime/{id}")
    public ResponseEntity<ClassTime> updateClassTimeDetails(@PathVariable int id, @RequestBody ClassTime classTime) {
        classTime.setId(id);
        ClassTime updatedClassTime = classTimeService.updateClassTimeDetails(classTime);

        if (updatedClassTime != null) {
            return ResponseEntity.ok(updatedClassTime);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deleteClassTime/{id}")
    public String deleteDetails(@PathVariable int id) {
        return classTimeService.deleteClassTimeDetails(id);
    }

    @GetMapping("/progCodes")
    public ResponseEntity<List<String>> getAllIntakeCodes() {
        return ResponseEntity.ok().body(classTimeService.getAllProgCodes());
    }

    @GetMapping("/dateProgCodes")
    public ResponseEntity<List<String>> getAllDateProgCodes() {
        return ResponseEntity.ok().body(classTimeService.getAllDateProgCodes());
    }

    @GetMapping("/countClassTime")
    public long countClassTime() {
        return classTimeService.countClassTime();
    }

    @GetMapping("/getClassTimeID/{enrollDateProgCode}")
    public Integer getClassTimeID(@PathVariable String enrollDateProgCode) {
        return classTimeService.getClassTimeIdByEnrollDateProgCode(enrollDateProgCode);
    }

    @GetMapping("/checkIfExists/{enrollDateProgCode}")
    public ResponseEntity<Boolean> checkIfExists(@PathVariable String enrollDateProgCode) {
        Integer existingId = classTimeService.getClassTimeIdByEnrollDateProgCode(enrollDateProgCode);
        return ResponseEntity.ok(existingId != null);
    }

    @GetMapping("/getEnrollDateProgCode/{enrollDateProgCode}")
    public ResponseEntity<List<ClassTime>> getByEnrollDateProgCode(@PathVariable String enrollDateProgCode) {
        List<ClassTime> result = classTimeService.getClassTimeByEnrollDateProgCode(enrollDateProgCode);
        return ResponseEntity.ok(result);
    }
}
