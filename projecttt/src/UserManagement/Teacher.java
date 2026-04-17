import AcademicManagement.Course;
import AcademicManagement.Mark;

import java.util.List;

public class Teacher extends User{
    private static final long serialversionUID = 1L;
    private List<Course> teachingCourses;

    public Teacher(String username,String password){
        super(username,password);
    }
    public void assignMark(Student s, Mark m){
       s.addMark(m);
       System.out.println("Teacher " + getUserName() + " assigned a mark to student " + s.getUserName());
    }
    public void addCourse(Course c){
        teachingCourses.add(c);
    }
}
