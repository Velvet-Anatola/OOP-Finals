import java.util.Scanner;

class GraduateStudent extends UniversityEntity implements CourseEnrollment, Billing, Grant, SpecialUpdate, Clearance, Record{
  private String thesisTopic;
  private double researchGrant;
  private boolean grantApplied;
  
  public GraduateStudent(String id, String fullName, String thesisTopic){
    super(id, fullName);
    this.thesisTopic = thesisTopic;
    this.researchGrant = 0.0;
    this.grantApplied = false;
  }
  
  public String getThesisTopic(){ return thesisTopic;  }
  public double getResearchGrant(){ return researchGrant;}
  public boolean getGrantApplied(){ return grantApplied;}


  @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

  @Override
    public void enrollCourse(String courseCode, int units) {
          if (addCourse(courseCode, units, 12)) {

            System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
        }
    }

  @Override //check if we can set just set it in the university entity
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            System.out.println(
                "[DROP] Dropped grad course " +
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
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (getTotalUnits() * ratePerUnit) +  labAndLibraryFee;

        if (grantApplied) {
          setBalance(gross - researchGrant);
        } else {
          setBalance(gross);
        }
        return getBalance();
    }

  @Override //check if we can set just set it in the university entity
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
    public void applyGrant(double flatAmount) {
      if (flatAmount <= 0){
        System.out.println("[ERROR] Grant amount must be greater than 0.");
        return;
      }
        grantApplied = true;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getFullName());
    }


  @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + coursesAsString());
        System.out.println("Current Balance: PHP " + getBalance());
    }

  @Override
    public void approveClearance() {
        printStandardClearance("Grad Student");
    }

  @Override
    public String getRecordSummary() {

        return "[GRAD] " + getId() + " - " + getFullName() + " (Thesis: " + thesisTopic + ")";
    }

  @Override
    public String getSpecialUpdateMenu() {

        return "1. Update Thesis Topic";
    }

  @Override //need to doublecheck
    public void updateSpecialAttribute(String option, String value) {
        if ("1".equals(option)) {
            this.thesisTopic = value.trim();
          
            System.out.println("New Thesis topic: " + this.thesisTopic) ;
            
            System.out.println("Updated successfully.");

        } else {

            System.out.println("[ERROR] Invalid update option.");
        }
    }
}
