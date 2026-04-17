import java.io.Serializable;
import java.util.List;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseName;
    private List<Student> students;
    private List<Teacher> teachers;

    public Course(String courseName){
        this.courseName = courseName;
    }
    public void addStudent(Student student){
        students.add(student);
    }
    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }
    public String getCourseName(){
        return courseName;
    }
}
