package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.ClassTime;
import sis.admin.Repository.ClassTimeRepo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Service
public class ClassTimeService {

    @Autowired
    private ClassTimeRepo classTimeRepo;

    public ClassTime saveClassTimeDetails(ClassTime classTime) {
        return classTimeRepo.save(classTime);
    }

    public List<ClassTime> getAllClassTimeDetails() {
        return classTimeRepo.findAll();
    }

    public ClassTime getClassTimeDetailsById(int id) {
        return classTimeRepo.findById(id).orElse(null);
    }

    public ClassTime updateClassTimeDetails(ClassTime classTime) {
        ClassTime updateClassTime = classTimeRepo.findById(classTime.getId()).orElse(null);

        if (updateClassTime != null) {
            updateClassTime.setEnrollDate(classTime.getEnrollDate());
            updateClassTime.setEnrollEndDate(classTime.getEnrollEndDate());
            updateClassTime.setEnrollTeacher(classTime.getEnrollTeacher());
            updateClassTime.setEnrollDayType(classTime.getEnrollDayType());
            updateClassTime.setEnrollCourseName(classTime.getEnrollCourseName());
            updateClassTime.setEnrollMarkTemplate(classTime.getEnrollMarkTemplate());
            updateClassTime.setEnrollProg(classTime.getEnrollProg());
            updateClassTime.setEnrollSemester(classTime.getEnrollSemester());
            updateClassTime.setEnrollCourse(classTime.getEnrollCourse());

            updateClassTime.setEnrollDateProgCode(
                    classTime.getEnrollProg() + "-" + classTime.getEnrollCourse() + "-" + formatDate(LocalDate.parse(classTime.getEnrollDate()))
            );

            return classTimeRepo.save(updateClassTime);
        }

        return null;
    }

    private String formatDate(LocalDate enrollDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
        return enrollDate.format(formatter);
    }

    public String deleteClassTimeDetails(int id) {
        classTimeRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<String> getAllProgCodes() {
        return classTimeRepo.findAllIntakeCodes();
    }

    public List<String> getAllDateProgCodes() {
        return classTimeRepo.findAllDateProgCodes();
    }

    public long countClassTime() {
        return classTimeRepo.count();
    }

    public Integer getClassTimeIdByEnrollDateProgCode(String enrollDateProgCode) {
        return classTimeRepo.findIdByEnrollDateProgCode(enrollDateProgCode);
    }

    public List<ClassTime> getClassTimeByEnrollDateProgCode(String enrollDateProgCode) {
        return classTimeRepo.findByEnrollDateProgCode(enrollDateProgCode);
    }
}
