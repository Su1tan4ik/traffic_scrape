public class Student {
    private String name;
    private int age;
    private int yearofstudy;
    public Student(String name,int age){
        this.name = name;
        this.age = age;
        this.yearofstudy = 1;
    }
    public String getname(){
        return name;
    }
    public int getage(){
        return age;
    }
    public int getyearofstudy(){
        return yearofstudy;
    }
    public void incyearofstudy(){
        yearofstudy++;
    }


}
