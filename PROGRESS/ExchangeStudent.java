class ExchangeStudent extends UniversityEntity {

    private static final int MAX_UNITS = 24;
    private static final double ADMIN_FEE = 5000.0;
    private static final double FOREIGN_SURCHARGE = 7500.0;

    private final String homeUniversity;
    private String visaStatus;
    private double discountRate = 0.0;

    public ExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
    }

    public String getHomeUniversity() {
        return homeUniversity;
    }

    public String getVisaStatus() {
        return visaStatus;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    private boolean isVisaActive() {
        return "ACTIVE".equalsIgnoreCase(visaStatus);
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from "
                + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (!isVisaActive()) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        if (addCourse(courseCode, units, MAX_UNITS)) {
            System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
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
        double discountedSurcharge = FOREIGN_SURCHARGE - (FOREIGN_SURCHARGE * discountRate);
        setBalance(ADMIN_FEE + discountedSurcharge);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
            System.out.println("[BILLING] Foreign wire/cash payment of PHP " + amount
                    + ". Remaining: PHP " + getBalance());
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Discount must be between 0.00 and 1.00.");
            return;
        }
        discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100)
                + "% discount to " + getFullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + coursesAsString()
                + " | Due: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0 && isVisaActive()) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }

    @Override
    public String getRecordSummary() {
        return "[EXCHANGE] " + getId() + " - " + getFullName() + " (" + homeUniversity + ")";
    }

    @Override
    public String getSpecialUpdateMenu() {
        return "1. Update Visa Status";
    }

    @Override
    public void updateSpecialAttribute(String option, String value) {
        if ("1".equals(option)) {
            if (value == null || value.trim().isEmpty()) {
                System.out.println("[ERROR] Visa status cannot be empty.");
                return;
            }
            visaStatus = value.trim().toUpperCase();
            System.out.println("[UPDATE] Visa status changed to: " + visaStatus);
        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }
}
