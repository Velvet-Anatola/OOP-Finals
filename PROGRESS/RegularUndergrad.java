
public class RegularUndergrad extends UniversityEntity {

    private final String program;
    private double discountRate;

    public RegularUndergrad(
            String id,
            String fullName,
            String program) {

        super(id, fullName);

        this.program = program;
        this.discountRate = 0.0;
    }

    public String getProgram() {
        return program;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    @Override
    public void registerToSystem() {

        System.out.println(
            "[REG] Undergrad " +
            getFullName() +
            " (" +
            getId() +
            ") registered under " +
            program
        );
    }

    @Override
    public void enrollCourse(String courseCode, int units) {

        if (addCourse(courseCode, units, 24)) {

            System.out.println(
                "[ENROLL] Added " +
                courseCode +
                " to " +
                getFullName()
            );
        }
    }

    @Override
    public void dropCourse(String courseCode) {

        if (removeCourse(courseCode)) {

            System.out.println(
                "[DROP] Dropped " +
                courseCode +
                " for " +
                getFullName()
            );

        } else {

            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateTuitionOrStipend() {

        double ratePerUnit = 1500.0;
        double miscellaneousFee = 4500.0;

        double gross =
                (getTotalUnits() * ratePerUnit)
                + miscellaneousFee;

        double finalBalance =
                gross - (gross * discountRate);

        setBalance(finalBalance);

        return getBalance();
    }

    @Override
    public void processPayment(double amount) {

        if (processStandardPayment(amount)) {

            System.out.println(
                "[BILLING] Payment of PHP " +
                amount +
                " received. Remaining balance: PHP " +
                getBalance()
            );
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {

        if (percentage < 0 || percentage > 1) {

            System.out.println(
                "[ERROR] Discount must be between 0.00 and 1.00."
            );

            return;
        }

        discountRate = percentage;

        System.out.println(
            "[GRANT] Applied " +
            (percentage * 100) +
            "% discount to " +
            getFullName()
        );
    }

    @Override
    public void issueTranscriptOrRecord() {

        System.out.println(
            "=== OFFICIAL RECORD: " +
            getFullName() +
            " [" +
            getId() +
            "] ==="
        );

        System.out.println(
            "Program: " +
            program +
            " | Units: " +
            getTotalUnits()
        );

        System.out.println(
            "Courses: " +
            coursesAsString()
        );

        System.out.println(
            "Current Balance: PHP " +
            getBalance()
        );
    }

    @Override
    public void approveClearance() {

        printStandardClearance("Undergrad");
    }

    @Override
    public String getRecordSummary() {

        return "[UNDERGRAD] " +
                getId() +
                " - " +
                getFullName() +
                " (" +
                program +
                ")";
    }

    @Override
    public String getSpecialUpdateMenu() {

        return "1. Update Degree Program";
    }

    @Override
    public void updateSpecialAttribute(
            String option,
            String value) {

        if ("1".equals(option)) {

            System.out.println(
                "[INFO] Degree program is immutable after registration."
            );

        } else {

            System.out.println("[ERROR] Invalid update option.");
        }
    }
}
