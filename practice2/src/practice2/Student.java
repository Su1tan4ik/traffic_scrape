package practice2;
public class Student {
    private String name;
    private int id;
    private int yearofstudy;
    public Student(String name,int id){
        this.name = name;
        this.id = id;
        this.yearofstudy = 1;
    }
    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }
    public int getyearofstudy(){
        return yearofstudy;
    }
    public void incyearofstudy(){
        yearofstudy++;
    }




}
