package Academic_Management;
import Enums.LessonType;
import Enums.Language;
import Authentication.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class Lesson implements Serializable {
    private static final long serialVersionUID = 1L;
    private LessonType type;
    private Language language;
    private Course course;

    public Lesson(LessonType type, Language lang, Course course) {
        this.type = type;
        this.language = lang;
        this.course = course;
    }

    public LessonType getType() {
        return type;
    }
}
