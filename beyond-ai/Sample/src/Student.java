import java.util.ArrayList;

public class Student {
	private String id;
	private String name;
	private int attendancePercent;
	private ArrayList<Double> marks;
	private ArrayList<String> subjects;

	public Student(String id, String name) {
		this.id = id;
		this.name = name;
		this.attendancePercent = 0;
		this.marks = new ArrayList<>();
	}

	/**
	 * Adds a mark to this student's list of marks.
	 *
	 * @param score the mark to add; must be between 0 and 100, inclusive
	 * @throws IllegalArgumentException if {@code score} is NaN or outside the
	 *         range 0 to 100
	 */
	public void addMark(double score) {
		if (Double.isNaN(score) || score < 0 || score > 100) {
			throw new IllegalArgumentException("Score must be between 0 and 100");
		}
		marks.add(score);
	}

	// public void addSubject(String sub){
	// 	if(sub == null || sub.isEmpty()){
	// 		throw new IllegalArgumentException("Subject cannot be null or empty");
	// 	}
	// 	subjects.add(sub);

	// }

	/**
	 * Calculates the arithmetic mean of this student's marks.
	 *
	 * @return the average mark, or {@code 0.0} when no marks have been added
	 */
	public double calculateAverage() {
		if (marks.isEmpty()) {
			return 0.0;
		}

		double total = 0.0;
		for (double mark : marks) {
			total += mark;
		}
		return total / marks.size();
	}

	public String getId() { return id; }
    public String getName() { return name; }
    public int getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(int attendancePercent) { 
        this.attendancePercent = attendancePercent; 
    }
}
