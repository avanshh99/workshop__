import java.util.Locale;

// public class ReportCard {
//     public static String generateReport(Student student) {
//         if (student == null) {
//             return "STUDENT REPORT: No student data";
//         }

//         String name = student.getName();
//         double average = student.calculateAverage();
//         String status = average >= 70.0 ? "PASS" : "FAIL";

//         StringBuilder report = new StringBuilder();
//         report.append(name == null ? "Unknown" : name)
//                 .append(" | Avg: ")
//                 .append(String.format(Locale.ROOT, "%.2f", average))
//                 .append(" | Status: ")
//                 .append(status);
//         return report.toString();
//     }
// }

public class ReportCard {
    //creates multiple due to '+' operations on String objects in memory
    public static String generateReport(Student student) {
        String report = "STUDENT REPORT: ";
        report = report + student.getName() + " | ";
        report = report + "Avg: " + student.calculateAverage() + " | ";
        if (student.calculateAverage() >= 40.0) {
            report = report + "Status: PASS";
        } else {
            report = report + "Status: FAIL";
        }
        return report;
    }
} 

