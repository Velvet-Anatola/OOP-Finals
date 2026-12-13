public class TeachingAssistant extends UniversityEntity implements CourseEnrollment, Billing, Scholarship, SpecialUpdate, Clearance, Record {
	private String assignedCourse;
	private double tuitionBalance = 0.0;
	private double monthlyStipend = 18000.0;

	public TeachingAssistant(String id, String fullName, String assignedCourse) {
		super(id, fullName);
		this.assignedCourse = assignedCourse;
	}

	public String getAssignedCourse() {
		return assignedCourse;
	}
	public double getTuitionBalance() {
		return tuitionBalance;
	}
	public double getMonthlyStipend() {
		return monthlyStipend;
	}


	@Override
	public void registerToSystem() {
		System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
	}

	@Override
	public void enrollCourse(String courseCode, int unit) {
		if (addCourse(courseCode, unit, 24)) {
			System.out.println("[ENROLL] TA " + getFullName() + " enrolled in " + courseCode.toUpperCase());
		}
		calculateTuitionOrStipend();
	}

	@Override
	public void dropCourse(String courseCode) {
		if (removeCourse(courseCode)) {
			System.out.println("[DROP] Dropped " + courseCode + " for " + getFullName());
		} else {
			System.out.println("[WARN] Course not found.");
		}
	}

	@Override
	public double calculateTuitionOrStipend() { //PENDING
		double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
		tuitionBalance = grossTuition - monthlyStipend;
		setBalance(tuitionBalance - getTotalPayment());
		return getBalance();
	}

	@Override
	public void processPayment(double amount) {
		if(processStandardPayment(amount)) {
			System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + calculateTuitionOrStipend());
		}
	}

	@Override
	public void applyScholarship(double percentage) { //PENDING
		monthlyStipend += (monthlyStipend * percentage);
		System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
	}

	@Override
	public void issueTranscriptOrRecord() {
		System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
		System.out.println("Enrolled: " + coursesAsString() + " | Net Ledger: PHP " + calculateTuitionOrStipend());
	}

	@Override 
	public void approveClearance() {
	    double balance = calculateTuitionOrStipend();
		if (balance <= 0) {
			setCleared(true);
			System.out.println("[CLEARANCE] TA " + getFullName() + " cleared.");
		} else {
		    setCleared(false);
			System.out.println("[CLEARANCE] HOLD: TA owes PHP " + balance);
		}
	}

	@Override
	public String getRecordSummary() {

		return "[TA] " +
		       getId() +
		       " - " +
		       getFullName() +
		       " (" +
		       getAssignedCourse() +
		       ")";
	}

	@Override
	public String getSpecialUpdateMenu() {

		return "1. Update Stipend Amount";
	}

	@Override
	public void updateSpecialAttribute(
	    String option,
	    String value) {

		if ("1".equals(option)) {
			this.monthlyStipend = Double.parseDouble(value);
			System.out.println(
			    "Update Stipend Amount: " + this.monthlyStipend + "."
			);
			System.out.println("Updated successfully.");
		} else {

			System.out.println("[ERROR] Invalid update option.");
		}
	}
}
