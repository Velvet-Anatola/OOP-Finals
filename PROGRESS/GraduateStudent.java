class GraduateStudent extends UniversityEntity {

  private static final int MAX_UNITS = 12;
  private static final double RATE_PER_UNIT = 2800.0;
  private static final double LAB_LIB_FEE = 6000.0;

  private String thesisTopic;
  private double researchGrant = 0.0;

  public GraduateStudent(String id, String fullName, String thesisTopic) {
    super(id, fullName);
    this.thesisTopic = thesisTopic;
  }

  public String getThesisTopic() {
    return thesisTopic;
  }

  public double getResearchGrant() {
    return researchGrant;
  }

  @Override
  public void registerToSystem() {
    System.out.println("[REG] Grad Student " + getFullName() + " (" + getId()
        + ") | Thesis: " + thesisTopic);
  }

  @Override
  public void enrollCourse(String courseCode, int units) {
    if (addCourse(courseCode, units, MAX_UNITS)) {
      System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
    }
  }

  @Override
  public void dropCourse(String courseCode) {
    if (removeCourse(courseCode)) {
      System.out.println("[DROP] Dropped grad course " + courseCode
          + " for " + getFullName());
    } else {
      System.out.println("[WARN] Course not found.");
    }
  }

  @Override
  public double calculateTuitionOrStipend() {
    double gross = (getTotalUnits() * RATE_PER_UNIT) + LAB_LIB_FEE;
    setBalance(gross - researchGrant);
    return getBalance();
  }

  @Override
  public void processPayment(double amount) {
    if (processStandardPayment(amount)) {
      System.out.println("[BILLING] Payment of PHP " + amount
          + " received. Remaining balance: PHP " + getBalance());
    }
  }

  @Override
  public void applyScholarshipOrGrant(double flatAmount) {
    if (flatAmount < 0) {
      System.out.println("[ERROR] Grant amount cannot be negative.");
      return;
    }
    researchGrant = flatAmount;
    System.out.println("[GRANT] Applied research grant of PHP "
        + flatAmount + " to " + getFullName());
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

  @Override
  public void updateSpecialAttribute(String option, String value) {
    if ("1".equals(option)) {
      if (value == null || value.trim().isEmpty()) {
        System.out.println("[ERROR] Thesis topic cannot be empty.");
        return;
      }
      thesisTopic = value.trim();
      System.out.println("[UPDATE] Thesis topic changed to: " + thesisTopic);
    } else {
      System.out.println("[ERROR] Invalid update option.");
    }
  }
}