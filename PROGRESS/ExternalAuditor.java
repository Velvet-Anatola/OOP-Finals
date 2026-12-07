class ExternalAuditor extends UniversityEntity {

    private static final double AUDIT_FEE_PER_COURSE = 2000.0;

    private final String organization;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    public String getOrganization() {
        return organization;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        // Auditors don't earn units — store as 0 units so maxUnits never blocks.
        if (addCourse(courseCode, 0, Integer.MAX_VALUE)) {
            System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
        }
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            System.out.println("[AUDIT] Removed " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateTuitionOrStipend() {
        setBalance(getCourses().size() * AUDIT_FEE_PER_COURSE);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
            System.out.println("[BILLING] Audit fee paid: PHP " + amount
                    + ". Remaining: PHP " + getBalance());
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Discount must be between 0.00 and 1.00.");
            return;
        }
        setBalance(getBalance() - (getBalance() * percentage));
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): "
                + getFullName() + " ===");
        System.out.println("Audited Courses: " + coursesAsString());
    }

    @Override
    public void approveClearance() {
        setCleared(getBalance() <= 0);
        System.out.println("[CLEARANCE] Library/Campus pass "
                + (getBalance() <= 0 ? "ACTIVE" : "SUSPENDED"));
    }

    @Override
    public String getRecordSummary() {
        return "[AUDITOR] " + getId() + " - " + getFullName() + " (" + organization + ")";
    }

    @Override
    public String getSpecialUpdateMenu() {
        return "1. Update Organization";
    }

    @Override
    public void updateSpecialAttribute(String option, String value) {
        if ("1".equals(option)) {
            System.out.println("[INFO] Organization is immutable after registration.");
        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }
}