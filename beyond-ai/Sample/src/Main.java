import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("1", "Vijay Singh");
        Student s2 = new Student("2", "Aryan");
        Student s3 = new Student("3", "Nikhil");

        s1.addMark(90);
        s1.addMark(20);
        s2.addMark(70);
        s3.addMark(60);

        // Put all students into the batch list
        List<Student> batch = new ArrayList<>();
        batch.add(s1);
        batch.add(s2);
        batch.add(s3);

        // Calculate rank directly from the batch
        int rank = GradeLookup.findRank(batch, s1);

        System.out.println("Student: " + s1.getName());
        System.out.println("Average Marks: " + s1.calculateAverage());
        System.out.println("Batch Rank: " + rank);

        // 3: Report Generation
        System.out.println("\n--- Report Cards ---");
        System.out.println(ReportCard.generateReport(s1));
        System.out.println(ReportCard.generateReport(s2));
        System.out.println(ReportCard.generateReport(s3));

        //4. batch avg
        double batchAvg = BatchAvg.getBatchAverage(batch);
        System.out.println("Total Batch Count: " + batch.size());
        System.out.println("Overall Batch Average: " + String.format("%.2f", batchAvg));
        System.out.println(); 
    }
}