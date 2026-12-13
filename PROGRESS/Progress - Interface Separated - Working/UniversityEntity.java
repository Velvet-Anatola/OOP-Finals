import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;


interface CourseEnrollment {
	void enrollCourse(String courseCode, int units);
	void dropCourse(String courseCode);
}
interface Billing {
	double calculateTuitionOrStipend();
	void processPayment(double amount);
}
interface Scholarship {
	void applyScholarship(double value);
}
interface Grant {
	void applyGrant(double value);
}
interface SpecialUpdate {
	String getSpecialUpdateMenu();
	void updateSpecialAttribute(String option, String value);
}
interface Clearance {
	void approveClearance();
}
interface Record {
	void issueTranscriptOrRecord();
}

/*
 * Abstract parent class
 * This class contains the common attributes and behavior
 * shared by all university entities
 */
abstract class UniversityEntity{

	private final String id;
	private final String fullName;

	private final Map<String, Integer> courses = new LinkedHashMap<>();

	private int totalUnits;
	private double totalPayment;
	private double balance;
	private double discountRate;
	private boolean cleared;
	

	protected UniversityEntity(String id, String fullName) {
		this.id = id;
		this.fullName = fullName;
		this.totalUnits = 0;
		this.totalPayment = 0;
		this.balance = 0.0;
		this.cleared = false;
	}

	public abstract String getRecordSummary();
	public abstract void registerToSystem();

	public final String getId() {
		return id;
	}

	public final String getFullName() {
		return fullName;
	}

	protected final int getTotalUnits() {
		return totalUnits;
	}

	public double getBalance() {
		return balance;
	}
	
	protected final void setBalance(double balance) {
		this.balance = Math.max(0.0, balance);
	}

	protected double getDiscountRate() {
		return discountRate;
	}

	protected void setDiscountRate(double discount) {
		if (discount < 0) {
			this.discountRate = 0.0;
		} else if (discount > 1) {
			this.discountRate = 1.00;
		} else {
			this.discountRate = discount;
		}
	}

	protected final boolean isCleared() {
		return cleared;
	}
	
	protected final void addTotalPayment(double payment){
	    this.totalPayment += payment;
	}
	
	protected double getTotalPayment(){
	    return totalPayment;
	}


	protected final void setCleared(boolean cleared) {
		this.cleared = cleared;
	}

	protected final void addBalance(double amount) {
		this.balance += amount;
	}

	protected final Map<String, Integer> getCourses() {
		return Collections.unmodifiableMap(courses);
	}

	/*
	 * Centralized course validation
	 * This prevents duplicated enrollment logic
	 */
	protected final boolean addCourse(String courseCode, int units, int maximumUnits) {
        courseCode = courseCode.trim().toUpperCase(); 
		if (courseCode == null || courseCode.trim().isEmpty()) {
			System.out.println("[ERROR] Course code cannot be empty.");
			return false;
		}

		if (units <= 0) {
			System.out.println("[ERROR] Units must be greater than zero.");
			return false;
		}

		if (courses.containsKey(courseCode)) {
			System.out.println("[ERROR] Course is already enrolled.");
			return false;
		}

		if (totalUnits + units > maximumUnits) {
			System.out.println("[ERROR] Maximum unit load (" +
			                   maximumUnits + ") exceeded for " + fullName);
			return false;
		}

		courses.put(courseCode, units);
		totalUnits += units;

		return true;
	}

	/*
	 * Removes the actual number of units of the course
	 * This fixes the old hardcoded "totalUnits 3".
	 */
	protected final boolean removeCourse(String courseCode) {

		if (!courses.containsKey(courseCode)) {
			return false;
		}

		int units = courses.remove(courseCode);
		totalUnits -= units;

		return true;
	}

	protected final String coursesAsString() {
		if (courses.isEmpty()) {
			return "None";
		}

		StringBuilder result = new StringBuilder();

		for (Map.Entry<String, Integer> entry : courses.entrySet()) {
			if (result.length() > 0) {
				result.append(", ");
			}

			result.append(entry.getKey())
			.append(" (")
			.append(entry.getValue())
			.append("u)");
		}

		return result.toString();
	}

	protected final boolean processStandardPayment(double amount) {
		if (amount <= 0) {
			System.out.println("[ERROR] Invalid payment amount.");
			return false;
		}if (amount > balance){
		    System.out.println("[ERROR] Payment Exceeds the remaining balance: " + balance);
		    return false;
		}
        addTotalPayment(amount);
		balance -= amount;

		if (balance < 0) {
			balance = 0;
		}

		return true;
	}

	protected final void printStandardClearance(String entityType) {

		if (balance <= 0) {
			cleared = true;

			System.out.println(
			    "[CLEARANCE] " + entityType + " " +
			    fullName + " is CLEARED."
			);

		} else {
			cleared = false;

			System.out.println(
			    "[CLEARANCE] HOLD: " +
			    fullName +
			    " still owes PHP " +
			    balance
			);
		}
	}
}
