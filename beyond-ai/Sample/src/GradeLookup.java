import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GradeLookup {
    
    public static int findRank(List<Student> batch, Student targetStudent) {
        if (batch == null || batch.isEmpty() || targetStudent == null) {
            return -1;
        }

        //all averages in list
        List<Double> averages = new ArrayList<>();
        for (Student s : batch) {
            if (s != null) {
                averages.add(s.calculateAverage());
            }
        }

        //sort 
        averages.sort(Collections.reverseOrder());

        //position of student
        double targetAvg = targetStudent.calculateAverage();
        for (int i = 0; i < averages.size(); i++) {
            if (averages.get(i) == targetAvg) {
                return i + 1; 
            }
        }

        return -1; 
    }
}