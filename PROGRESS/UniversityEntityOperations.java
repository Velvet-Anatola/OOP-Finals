import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public interface UniversityEntityOperations {

    void registerToSystem();

    void enrollCourse(String courseCode, int units);

    void dropCourse(String courseCode);

    double calculateTuitionOrStipend();

    void processPayment(double amount);

    void applyScholarshipOrGrant(double value);

    void issueTranscriptOrRecord();

    void approveClearance();

    String getRecordSummary();

    String getSpecialUpdateMenu();

    void updateSpecialAttribute(String option, String value);

    String getId();

    String getFullName();
}


/*
 * Abstract parent class
 * This class contains the common attributes and behavior
 * shared by all university entities
 */
abstract class UniversityEntity implements UniversityEntityOperations {

    private final String id;
    private final String fullName;

    private final Map<String, Integer> courses = new LinkedHashMap<>();

    private int totalUnits;
    private double balance;
    private double discountRate;
    private boolean cleared;

    protected UniversityEntity(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.totalUnits = 0;
        this.balance = 0.0;
        this.cleared = false;
    }

    @Override
    public final String getId() {
        return id;
    }

    @Override
    public final String getFullName() {
        return fullName;
    }

    protected final int getTotalUnits() {
        return totalUnits;
    }

    protected final double getBalance() {
        return balance;
    }
    
    protected double getDiscountRate() {
        return discountRate; 
    }

    protected final boolean isCleared() {
        return cleared;
    }

    protected final void setBalance(double balance) {
        this.balance = Math.max(0.0, balance);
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
        }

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
