package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.Course;
import sis.admin.Repository.CourseRepo;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepo courseRepo;

    public Course saveCourseDetails(Course course)
    {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourseDetails()
    {
        return courseRepo.findAll();
    }

    public Course getCourseDetailsById(int id)
    {
        return courseRepo.findById(id).orElse(null);
    }

    public Course updateCourseDetails(Course course)
    {
        Course updateCourse = courseRepo.findById(course.getId()).orElse(null);
        if(updateCourse != null)
        {
            updateCourse.setCourseName(course.getCourseName());
            updateCourse.setCourseCode(course.getCourseCode());
            updateCourse.setCourseTeachingDay(course.getCourseTeachingDay());
            updateCourse.setCourseRevisionDay(course.getCourseRevisionDay());
            updateCourse.setCoursePresentationDay(course.getCoursePresentationDay());
            updateCourse.setCourseExamDay(course.getCourseExamDay());
            updateCourse.setCourseBufferDay(course.getCourseBufferDay());
            updateCourse.setProgCode(course.getProgCode());
            updateCourse.setCourseTotalDay(course.getCourseTotalDay());
            updateCourse.setCourseCredit(course.getCourseCredit());

            courseRepo.save(updateCourse);
            return updateCourse;
        }

        return null;
    }

    public String deleteCourseDetails(int id)
    {
        courseRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<String> getAllCourseCodes() {
        return courseRepo.findAllCourseCodes();
    }

    public List<String> getAllCourseName() {
        return courseRepo.findAllCourseNames();
    }

    public long countCourse() {
        return courseRepo.count();
    }

    public List<String> getCourseNameByCourseCode(String courseCode) {
        return courseRepo.findCourseNameByCourseCode(courseCode);
    }

    public List<String> getCourseCodeByCourseName(String courseName) {
        return courseRepo.findCourseCodeByCourseName(courseName);
    }

    public List<String> getCourseCreditByCourseCode(String courseCode) {
        return courseRepo.findCourseCreditByCourseCode(courseCode);
    }

    public List<String> getCourseCodeByProgCode(String progCode) {
        return courseRepo.findCourseCodeByProgCode(progCode);
    }
}
