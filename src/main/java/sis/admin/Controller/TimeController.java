package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.Time;
import sis.admin.Service.TimeService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/time")
public class TimeController {

    @Autowired
    private TimeService timeService;

    @PostMapping("/addTime")
    public Time postTimeDetails(@RequestBody Time time)
    {
        return timeService.saveTimeDetails(time);
    }

    @GetMapping("/getTimeDetails")
    public List<Time> getTimeDetails()
    {
        return timeService.getAllTimeDetails();
    }

    @GetMapping("/getTimeByID/{id}")
    public Time fetchDetailsById(@PathVariable int id)
    {
        return timeService.getTimeDetailsById(id);
    }

    @PutMapping("/updateTime/{id}")
    public Time updateTimeDetails(@PathVariable int id, @RequestBody Time time) {
        time.setId(id);
        return timeService.updateTimeDetails(time);
    }

    @DeleteMapping("/deleteTime/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return timeService.deleteClassTimeDetails(id);
    }

    @GetMapping("/time-info")
    public ResponseEntity<List<String>> getTimeInfo() {
        List<String> timeInfo = timeService.getTimeInfo();

        if (timeInfo.isEmpty()) {
            return ResponseEntity.noContent().build(); // Return 204 if no teachers found
        }
        return ResponseEntity.ok(timeInfo); // Return 200 with the list of teacher names
    }
}
