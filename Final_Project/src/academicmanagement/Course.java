package Academic_Management;
import UserManagement.Student;
import UserManagement.Teacher;
import Authentication.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseName;
    private int credits;
    private List<Teacher> instructors = new ArrayList<>();
    private boolean isMajor;
    private boolean isMinor;
    private boolean isFreeElective;
    private List<Student> registeredStudents = new ArrayList<>();

    public Course(String name, int credits, boolean major, boolean minor, boolean freeElective) {
        this.courseName = name;
        this.credits = credits;
        this.isMajor = major;
        this.isMinor = minor;
        this.isFreeElective = freeElective;
    }

    public void addInstructor(Teacher t) {
        instructors.add(t);
        Logger.getInstance().log("Instructor " + t.getUsername() + " added to course " + courseName);
    }

    public void registerStudent(Student s) {
        // Here we might do more checks (year, major, etc.)
        registeredStudents.add(s);
        Logger.getInstance().log("Student " + s.getUsername() + " registered for course " + courseName);
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public List<Student> getRegisteredStudents() {
        return registeredStudents;
    }

    @Override
    public String toString() {
        return "Course: " + courseName + " (Credits: " + credits + ")";
    }
}

