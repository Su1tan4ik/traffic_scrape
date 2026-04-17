import java.io.Serializable;

public class ResearchPaper implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;

    public ResearchPaper(String  title){
        this.title = title;
    }
    public String toString() {
        return "ResearchPaper: " + title;
    }
}
