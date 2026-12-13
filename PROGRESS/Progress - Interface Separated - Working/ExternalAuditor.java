import java.util.ArrayList;

class ExternalAuditor extends UniversityEntity implements CourseEnrollment, Billing, SpecialUpdate, Clearance, Record{
    private String organization;
    private ArrayList<String> auditedCourses = new ArrayList<String>();
    private double flatFeeBalance = 0.0;
    public ExternalAuditor(String id, String fullName, String organization){
        super(id, fullName);
        this.organization = organization;
    }
  
    public String getOrganization(){ return organization; }
    public ArrayList<String> getAudits() { return (auditedCourses); }
    public double getFlatFeeBalance(){ return flatFeeBalance;}



    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override //confused
    public void enrollCourse(String courseCode, int units) {
        if (addCourse(courseCode, units, 100)) {
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
        }

    }

    @Override
    public void dropCourse(String courseCode) {
           if (removeCourse(courseCode)) {
        System.out.println("[AUDIT] Removed " + courseCode);
        }else {

            System.out.println("[WARN] Course not found.");
        }
    }

    @Override //need to double check
    public double calculateTuitionOrStipend() {
        this.flatFeeBalance = getTotalUnits() * 2000.0;
        setBalance(flatFeeBalance - (flatFeeBalance * getDiscountRate()));
        return getBalance();
    }

    @Override //need to double check
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + flatFeeBalance);
        }
    }

/*    @Override //confused about this?
    public void applyScholarshipOrGrant(double percentage) {
        setDiscountRate(percentage);
        System.out.println("[BILLING] Corporate partner discount applied.");
    }
*/
    @Override //not done
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + getCourses() + " [AUDIT]");
    }

    @Override //not done
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (flatFeeBalance <= 0 ? "ACTIVE" : "SUSPENDED"));
    }

      @Override //not done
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

    @Override //double check
    public void updateSpecialAttribute(
            String option,
            String value) {

        if ("1".equals(option)) {
                enrollCourse(value,1);
            
        }
        else if ("2".equals(option)) {
            dropCourse(value);
            
        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }
}
