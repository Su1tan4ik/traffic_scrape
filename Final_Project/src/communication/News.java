package Comunication;

import Authentication.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a news item in the system.
 */
public class News implements Serializable {
    private static final long serialVersionUID = 1L;
    private String topic;
    private String content;
    private boolean isPinned;
    private List<String> comments;

    public News(String topic, String content, boolean isPinned) {
        this.topic = topic;
        this.content = content;
        this.isPinned = isPinned;
        this.comments = new ArrayList<>();
    }

    public void addComment(String comment) {
        comments.add(comment);
        Logger.getInstance().log("News \"" + topic + "\" received a new comment: " + comment);
    }

    @Override
    public String toString() {
        return (isPinned ? "[PINNED] " : "") + "News: " + topic + "\n" + content + "\nComments: " + comments;
    }

    public String getTopic() {
        return topic;
    }
}

