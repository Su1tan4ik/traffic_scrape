import AcademicManagement.Course;

public class Manager extends Employee{
    private static final long serialVersionUID = 1L;

    public Manager(String username,String password){
        super(username,password);
    }
    public void approveStudentRegistration(Student s, Course c){
        c.addStudent(s);
        System.out.println("Manager " + getUserName() + " approved " + s.getUserName() + " for " + c.getCourseName());
    }


}
