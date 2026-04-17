package Authentifiaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;



public class Logger {
    private static Logger instance;
    private List<String> logs;

    private Logger() {
        logs = new ArrayList<>();
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        logs.add(timeStamp + " - " + message);
        System.out.println("LOG: " + timeStamp + " - " + message); // Optional: Print to console
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs);
    }
}

