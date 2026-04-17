package Comunication;

import AcademicManagement.Mark;
import java.util.List;

/**
 * Generates reports based on student marks.
 */
public class Report {
    /**
     * Generates a simple report on marks.
     *
     * @param marks The list of marks to include in the report.
     */
    public static void generateReport(List<Mark> marks) {
        if (marks.isEmpty()) {
            System.out.println("No marks available to generate report.");
            return;
        }

        double totalFinalMarks = 0;
        for (Mark m : marks) {
            totalFinalMarks += m.getFinalMark();
        }

        double averageFinalMark = totalFinalMarks / marks.size();
        System.out.println("Report: Average Final Mark: " + averageFinalMark);
    }
}
