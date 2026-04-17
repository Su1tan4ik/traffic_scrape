import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
    private User from;
    private User to;
    private String text;

    public Message(User from, User to, String text){
        this.from = from;
        this.to = to;
        this.text = text;
    }
    public String toString() {
        return "Message from " + from.getUserName() + " to " + to.getUserName() + ": " + text;
    }

}
