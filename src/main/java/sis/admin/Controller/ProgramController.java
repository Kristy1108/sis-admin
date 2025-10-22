package sis.admin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.admin.Entity.Program;
import sis.admin.Service.ProgramService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/program")
public class ProgramController {

    @Autowired
    private ProgramService programService;

    @PostMapping("/addProgram")
    public Program postProgramDetails(@RequestBody Program program)
    {
        return programService.saveProgramDetails(program);
    }

    @GetMapping("/getProgramDetails")
    public List<Program> getProgramDetails()
    {
        return programService.getAllProgramDetails();
    }

    @GetMapping("/getProgramByID/{id}")
    public Program fetchDetailsById(@PathVariable int id)
    {
        return programService.getProgramDetailsById(id);
    }

    @PutMapping("/updateProgram/{id}")
    public Program updateProgramDetails(@PathVariable int id, @RequestBody Program program) {
        program.setId(id);
        return programService.updateProgramDetails(program);
    }

    @DeleteMapping("/deleteProgram/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return programService.deleteClassProgramDetails(id);
    }

    @GetMapping("/program-info")
    public ResponseEntity<List<Program>> getProgramInfo() {
        List<Program> programInfo = programService.getProgramInfo(); // Ensure it returns List<Program>

        if (programInfo.isEmpty()) {
            return ResponseEntity.noContent().build(); // Return 204 if no data found
        }
        return ResponseEntity.ok(programInfo); // Return 200 with the list of programs
    }

    @GetMapping("/countProgram")
    public long countProgram() {
        return programService.countProgram();
    }

    @GetMapping("/getProgramName/{programCode}")
    public ResponseEntity<String> getProgramName(@PathVariable String programCode) {
        String programName = programService.getProgramNameByCode(programCode);
        if (programName == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(programName);
    }

}
