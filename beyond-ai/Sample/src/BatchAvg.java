import java.util.List;

public class BatchAvg {
    public static double getBatchAverage(List<Student> students) {
        double totalSum = 0;    
        for (int i = 0; i <= students.size(); i++) {
            totalSum += students.get(i).calculateAverage();
        }
        return totalSum / students.size();
        // 3 bugs -> index out of bound, divide by zero, null pointer exception
    }
}


// import java.util.List;

// public class BatchAvg {
//     public static double getBatchAverage(List<Student> students) {
//         if (students == null || students.isEmpty()) {
//             return 0.0;
//         }

//         double totalSum = 0.0;
//         int validStudentCount = 0;
//         for (Student student : students) {
//             if (student != null) {
//                 totalSum += student.calculateAverage();
//                 validStudentCount++;
//             }
//         }

//         return validStudentCount == 0 ? 0.0 : totalSum / validStudentCount;
//     }
// }