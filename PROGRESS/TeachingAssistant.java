class TeachingAssistant extends UniversityEntity {
  private String assignedCourse;
  private double tuitionBalance = 0.0;
  private double monthlyStipend = 0.0;

  public TeachingAssistant(String id, String fullName, String assignedCourse){
    super(id, fullName);
    this.assignedCourse = assignedCourse;
  }

  public String getAssignedCourse(){ return assignedCourse;}
  public double getTuitionBalance(){ return tuitionBalance;}
  public double getMonthlyStipend(){ return monthlyStipend;}


 @Override
 public void registerToSystem(){
  System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
 }

 @Override
 public void enrollCourse(String courseCode, int unit){
   if (addCourse(courseCode, unit, 24)) {//not sure if it's 24 units -angelo
            System.out.println("[ENROLL] TA " + getFullName() + " enrolled in " + courseCode);
        }
 }

 @Override
 public void dropCourse(String courseCode){
  if (removeCourse(courseCode)) {

          if (removeCourse(courseCode)) {
            System.out.println("[DROP] Dropped " + courseCode + " for " + getFullName());
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }
 }

 @Override
    public double calculateTuitionOrStipend() {
        double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
        tuitionBalance = grossTuition - monthlyStipend;
        setBalance(tuitionBalance);
        return getBalance();
    }

@Override
    public void processPayment(double amount) {
        if(processStandardPayment(amount)){
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + tuitionBalance);
        }
    }

    @Override //NOT YET DONE
    public void applyScholarshipOrGrant(double percentage) {
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + enrolledCourses + " | Net Ledger: PHP " + tuitionBalance);
    }

    @Override //NOT YET DONE
    public void approveClearance() {
        if (tuitionBalance <= 0) {
            setCleared(true);
            System.out.println("[CLEARANCE] TA " + getFullName() + " cleared.");
        } else {
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + tuitionBalance);
        }
    }


   @Override //NOT YET DONE
    public String getRecordSummary() {

        return "[TA] " +
                getId() +
                " - " +
                getFullName() +
                " (" +
                homeUniversity +
                ")";
    }

    @Override //NOT YET DONE
    public String getSpecialUpdateMenu() {

        return "1. Change Assigned Course";
    }

    @Override //NOT YET DONE
    public void updateSpecialAttribute(
            String option,
            String value) {

        if ("1".equals(option)) {

            System.out.println(
                "New Assigned Course:  ."
            );
            this.assignedCourse = scanner.nextLine();
            System.out.println("Updated successfully.");


        } else {

            System.out.println("[ERROR] Invalid update option.");
        }
    }

}
