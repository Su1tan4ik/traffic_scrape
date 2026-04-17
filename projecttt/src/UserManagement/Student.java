import AcademicManagement.Course;
import AcademicManagement.Mark;

import java.util.ArrayList;
import java.util.List;

class Student extends User {
    private static final long serialVersionUID = 1L;
    private List<Course> courses = new ArrayList<>();
    private List<Mark> marks = new ArrayList<>();

    public Student(String username, String password) {
        super(username, password);
    }
    public void registerCourse(Course c){
        courses.add(c);
        System.out.println(getUserName() + " registered for course: " + c.getCourseName());
    }
    public void addMark(Mark m){
        marks.add(m);
    }
    public void viewMarks(){
        if(marks.isEmpty()){
            System.out.println(getUserName() + " has no marks");
        }else{
            marks.forEach(System.out::println);
        }
    }
}
