class TeachingAssistant extends UniversityEntity {

    private static final int MAX_UNITS = 24;
    private static final double RATE_PER_UNIT = 2800.0;
    private static final double LAB_LIB_FEE = 6000.0;
    private static final double DEFAULT_STIPEND = 18000.0;

    private final String assignedCourse;
    private double monthlyStipend = DEFAULT_STIPEND;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    public double getMonthlyStipend() {
        return monthlyStipend;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName()
                + " assigned to assist " + assignedCourse);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (addCourse(courseCode, units, MAX_UNITS)) {
            System.out.println("[ENROLL] TA " + getFullName() + " enrolled in " + courseCode);
        }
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
    public double calculateTuitionOrStipend() {
        double gross = (getTotalUnits() * RATE_PER_UNIT) + LAB_LIB_FEE;
        setBalance(gross - monthlyStipend);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
            System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount
                    + ". Net Balance: PHP " + getBalance());
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Stipend increase must be between 0.00 and 1.00.");
            return;
        }
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + getFullName()
                + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + coursesAsString()
                + " | Net Ledger: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        printStandardClearance("TA");
    }

    @Override
    public String getRecordSummary() {
        return "[TA] " + getId() + " - " + getFullName() + " (Assisting: " + assignedCourse + ")";
    }

    @Override
    public String getSpecialUpdateMenu() {
        return "1. Update Monthly Stipend";
    }

    @Override
    public void updateSpecialAttribute(String option, String value) {
        if ("1".equals(option)) {
            try {
                double newStipend = Double.parseDouble(value);
                if (newStipend < 0) {
                    System.out.println("[ERROR] Stipend cannot be negative.");
                    return;
                }
                monthlyStipend = newStipend;
                System.out.println("[UPDATE] Monthly stipend changed to PHP " + monthlyStipend);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid stipend amount.");
            }
        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }
}