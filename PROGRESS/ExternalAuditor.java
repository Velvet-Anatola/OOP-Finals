import java.util.ArrayList;

class ExternalAuditor extends UniversityEntity implements Billing, Scholarship, SpecialUpdate, Clearance, Record{
    private String organization;
    private double flatFeeBalance = 0.0;
    public ExternalAuditor(String id, String fullName, String organization){
        super(id, fullName);
        this.organization = organization;
    }
  
    public String getOrganization(){ return organization; }
    public double getFlatFeeBalance(){ return flatFeeBalance;}


    private void addAuditCourse(String courseCode, int units) {
        if (addCourse(courseCode, units, 100)) {
        System.out.println("[AUDIT] Added " + courseCode.toUpperCase() + " to audit list.");
        }
        calculateTuitionOrStipend();
    }

    private void removeAuditCourse(String courseCode) {
           if (removeCourse(courseCode)) {
        System.out.println("[AUDIT] Removed " + courseCode);
        }else {

            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }


    @Override
    public double calculateTuitionOrStipend() {
        this.flatFeeBalance = getTotalUnits() * 2000.0;
        double calculation = flatFeeBalance - (flatFeeBalance * getDiscountRate());
        setBalance(calculation - getTotalPayment());
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + calculateTuitionOrStipend());
        }
    }

    @Override
    public void applyScholarship(double percentage) {
        if (percentage < 0 || percentage > 1) {
			System.out.println("[ERROR] Discount must be between 0.00 and 1.00.");
			return;
		}
        
        setDiscountRate(percentage);
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + coursesAsString() + " [AUDIT]");
    }

    @Override
    public void approveClearance() {
        boolean clear = calculateTuitionOrStipend() <= 0;
        setCleared(clear);
        System.out.println("[CLEARANCE] Library/Campus pass " + (clear ? "ACTIVE" : "SUSPENDED"));
    }

      @Override
    public String getRecordSummary() {

        return "[AUDITOR] " +
                getId() +
                " - " +
                getFullName();
    }

    @Override
    public String getSpecialUpdateMenu(){
        return "1. Add Audited Course\n2. Remove Audited Course";
    }

    @Override
    public void updateSpecialAttribute(
            String option,
            String value) {

        if ("1".equals(option)) {
                addAuditCourse(value,1);
            
        }
        else if ("2".equals(option)) {
            removeAuditCourse(value);
            
        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }
}
