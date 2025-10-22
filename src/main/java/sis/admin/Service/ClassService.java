package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.Class;
import sis.admin.Repository.ClassRepo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ClassService {

    @Autowired
    public ClassRepo classRepo;

    public Class saveClassDetails(Class classTime)
    {
        return classRepo.save(classTime);
    }

    public List<Class> getAllClassDetails()
    {
        return classRepo.findAll();
    }

    public Class getClassDetailsById(long id)
    {
        return classRepo.findById(id).orElse(null);
    }

    public Class updateClassDetails(Class classTime)
    {
        Class updateClassTime = classRepo.findById(classTime.getId()).orElse(null);
        if(updateClassTime != null)
        {
            updateClassTime.setClassEnrollDateProgCode(classTime.getClassEnrollDateProgCode());
            updateClassTime.setClassCourse(classTime.getClassCourse());
            updateClassTime.setClassStudents(classTime.getClassStudents());
            updateClassTime.setClassCourseCode(classTime.getClassCourseCode());
            updateClassTime.setClassTeacherName(classTime.getClassTeacherName());
            updateClassTime.setClassProgram(classTime.getClassProgram());
            updateClassTime.setClassStartDate(classTime.getClassStartDate());
            updateClassTime.setClassEndDate(classTime.getClassEndDate());
            updateClassTime.setClassDayType(classTime.getClassDayType());
            updateClassTime.setClassStudentsID(classTime.getClassStudentsID());
            updateClassTime.setClassTime(classTime.getClassTime());
            updateClassTime.setClassIntake(classTime.getClassIntake());
            updateClassTime.setClassSemester(classTime.getClassSemester());
            updateClassTime.setClassMarkingTemplate(classTime.getClassMarkingTemplate());

            classRepo.save(updateClassTime);
            return updateClassTime;
        }

        return null;
    }

    public String deleteClassDetails(long id)
    {
        classRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<Class> findByClassStudents(String classEnrollDateProgCode, String classCourse)
    {
        return classRepo.findClassByClassEnrollDateProgCodeAndClassCourse(classEnrollDateProgCode, classCourse);
    }

    public List<String> getStudentNamesAndIDsByEnrollDateAndCourseCode(String enrollDate, String courseCode) {
        List<Object[]> results = classRepo.findStudentNamesAndIDsByEnrollDateAndCourseCode(enrollDate, courseCode);
        if (results.isEmpty()) {
            return new ArrayList<>();
        }

        // Process the Object[] to List<String>
        List<String> studentNamesAndIDs = new ArrayList<>();
        for (Object obj : results.get(0)) {
            studentNamesAndIDs.add(obj.toString());
        }

        return studentNamesAndIDs;
    }

    /*public List<String> getStudentNamesByEnrollDateAndCourseCode(String enrollDate, String courseCode) {
        return classRepo.findStudentNamesByEnrollDateAndCourseCode(enrollDate, courseCode);
    }*/

    public List<String> getCouseCodeByEnrollDate(String enrollDate) {
        return classRepo.findCourseCodeByEnrollDate(enrollDate);
    }

    public void updateClassTime(Long id, String classTime) {
        classRepo.updateClassTime(classTime, id);
    }

    public List<Class> findByClassStudentsID(String classStudentsID, String classProgram) {
        return classRepo.findByClassStudentsID(classStudentsID, classProgram);
    }

    public List<Class> findByClassStudentsID(String classStudentsID) {
        return classRepo.findByClassStudentsID(classStudentsID);
    }

    public List<Class> findByMultipleStudentIDs(List<String> studentIDs) {
        List<Class> matchedClasses = new ArrayList<>();

        for (String studentID : studentIDs) {
            List<Class> classes = classRepo.findByClassStudentsID(studentID.trim());
            for (Class cls : classes) {
                if (!matchedClasses.contains(cls)) {
                    matchedClasses.add(cls); // Avoid duplicates
                }
            }
        }
        return matchedClasses;
    }

    public List<String> getClassCourseCodeByClassStudentsID(String classStudentsID) {
        return classRepo.findClassCourseCodeByClassStudentsID(classStudentsID);
    }

    public List<Class> getClassInfoByEnrollDate(String classEnrollDateProgCode) {
        return classRepo.findByClassEnrollDateProgCode(classEnrollDateProgCode);
    }

    public List<Class> getClassInfoByEnrollDateAndClassSemester(String classEnrollDateProgCode, String classSemester) {
        return classRepo.findByClassEnrollDateProgCodeAndClassSemester(classEnrollDateProgCode, classSemester);
    }

    public List<String> getTeacherNameByClassEnrollDateProgCode(String classEnrollDateProgCode) {
        return classRepo.findTeacherNameByClassEnrollDateProgCode(classEnrollDateProgCode);
    }

}
