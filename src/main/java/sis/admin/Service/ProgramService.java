package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.Program;
import sis.admin.Repository.ProgramRepo;

import java.util.List;

@Service
public class ProgramService {

    @Autowired
    private ProgramRepo programRepo;

    public Program saveProgramDetails(Program program)
    {
        return programRepo.save(program);
    }

    public List<Program> getAllProgramDetails()
    {
        return programRepo.findAll();
    }

    public Program getProgramDetailsById(int id)
    {
        return programRepo.findById(id).orElse(null);
    }

    public Program updateProgramDetails(Program program)
    {
        Program updateProgram = programRepo.findById(program.getId()).orElse(null);
        if(updateProgram != null)
        {
            updateProgram.setProgramName(program.getProgramName());
            updateProgram.setProgramCode(program.getProgramCode());

            programRepo.save(updateProgram);
            return updateProgram;
        }

        return null;
    }

    public String deleteClassProgramDetails(int id)
    {
        programRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<Program> getProgramInfo() {
        return programRepo.findProgramInfo();
    }

    public long countProgram() {
        return programRepo.count();
    }

    public String getProgramNameByCode(String programCode) {
        return programRepo.findProgramNameByProgramCode(programCode);
    }
}
