import java.io.Serializable;

public class Mark implements Serializable {
    private static final long serialVersionUID = 1L;
    private double att1;
    private double att2;
    private double finalMark;

    public Mark(double att1, double att2,double finalMark1){
        this.att1 = att1;
        this.att2 = att2;
        this.finalMark = finalMark;
    }
    public String toString() {
        return "Mark: att1=" + att1 + ", att2=" + att2 + ", final=" + finalMark;
    }

}
