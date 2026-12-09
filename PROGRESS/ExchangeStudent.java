class ExchangeStudent extends UniversityEntity {
  private final String homeUniversity;
  private String visaStatus;
  

    public ExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus){
    super(id, fullName);
    this.homeUniversity = homeUniversity;
    this.visaStatus = visaStatus;
    }

    public String getHomeUniversity(){ return homeUniversity;}
    public String getVisaStatus() { return visaStatus;       }
    public double getDiscountRate() {   return discountRate; } //we can put this in universityEntity

  @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + getHomeUniversity() + " (Visa: " + getVisaStatus()
         + ")");
    }

  @Override
    public void enrollCourse(String courseCode, int units) {
        if (!getVisaStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        if (addCourse(courseCode, units, 24)) {
            System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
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
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        double discounted = foreignStudentSurcharge - (foreignStudentSurcharge * discountRate);

        setBalance(adminFee + discounted);

        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (processStandardPayment(amount)) {
            System.out.println("[BILLING] Foreign wire/cash payment of PHP "
                    + amount + ". Remaining: PHP " + getBalance());
        }
    }

    @Override // 
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println(
                "[ERROR] Discount must be between 0.00 and 1.00.");
            return;
        }

        this.discountRate = percentage;

        System.out.println(
            "[GRANT] Applied " +
            (percentage * 100) +
            "% discount to " +
            getFullName()
        );
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + coursesAsString() + " | Due: PHP " + getBalance());
    }


    @Override
    public void approveClearance() {
        if (getBalance() <= 0 && getVisaStatus().equalsIgnoreCase("ACTIVE")) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }

    @Override
    public String getRecordSummary() {

        return "[EXCHANGE] " +
                getId() +
                " - " +
                getFullName() +
                " (" +
                getHomeUniversity() +
                ")";
    }

    @Override
    public String getSpecialUpdateMenu() {

        return "1. Update Visa Status";
    }

    @Override
    public void updateSpecialAttribute(
            String option,
            String value) {

        if ("1".equals(option)) {
            this.visaStatus = value.trim();
            System.out.println(
                "New Visa Status: " + this.visaStatus // old code did not print new status to console
            );
          
          System.out.println(
                "Updated successfully."
            );

        } else {

            System.out.println("[ERROR] Invalid update option.");
        }
    }


}
