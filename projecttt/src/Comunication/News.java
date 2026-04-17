import java.io.Serializable;

public class News implements Serializable {
    private static final long serialVersionUID = 1L;
    private String content;
    private String topic;

    public News(String content, String title){
        this.content = content;
        this.topic = title;
    }
    public void showNews() {
        System.out.println("News: " + topic);
        System.out.println(content);
    }

}
