package problem5;

public class PhdStudent extends Student {
    private String researchArea;

    public PhdStudent(String name,int age,String major,String researchArea) {
        super(name,age,major);
        this.researchArea = researchArea;
    }
    public String getOccupation() {
        return "PhD Student - " + researchArea;
    }
}
