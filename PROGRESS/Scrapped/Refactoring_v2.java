import java.util.ArrayList;
import java.util.Scanner;


interface UniversityEntityOperations {
    void registerToSystem();
    void enrollCourse(String courseCode, int units);
    void dropCourse(String courseCode);
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double percentage);
    void issueTranscriptOrRecord();
    void approveClearance();
}


abstract class Person implements UniversityEntityOperations{
  private String id;
  private String fullName;
  protected List<Course> courses = new ArrayList<>();
  protected double balance;
  protected boolean cleared;

  Person (String id, String fullName){
    this.id = id;
    this.fullName = fullName;
  }

  public String getID(){       return id;       }
  public String getfullName(){ return fullName; }
  public double getBalance() { return balance;  }
  public boolean isCleared(){  return cleared;  }
  //missing list<course> *not sure how to do that*
  //still missing methods
}


class RegularUndergrad extends Person {
  private String program;
  private double discountRate;

  RegularUndergrad(String id, String fullName,String program){
    super(id, fullName);
    this.program = program;
  }
  
  public String getProgram(){ return program;       }
  public double discountRate(){ return discountRate;}
  

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getfullName() + " (" + getID() + ") registered under " + program);
    }

     @Override
    public void enrollCourse(String courseCode, int units) {
        if (totalUnits + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + getfullName());
            return;
        }
        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added " + courseCode + " to " + getfullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                totalUnits -= 3; // Hardcoded assumption
                System.out.println("[DROP] Dropped " + courseCode + " for " + getfullName());
                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (totalUnits * ratePerUnit) + miscFee;
        balance = gross - (gross * discountRate);
        return balance;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        balance -= amount;
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getfullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getfullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] " + getfullName() + " is CLEARED for exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: " + getfullName() + " still owes PHP " + balance);
        }
    }
}


class GraduateStudent extends Person {
  private String thesisTopic;
  private double researchGrant = 0.0;
  
  GraduateStudent(String id, String fullName, String thesisTopic){
    super(id, fullName);
    this.thesisTopic = thesisTopic;
  }
  
  public String getThesisTopic(){ return thesisTopic;  }
  public double researchGrant() { return researchGrant;}

}

class ExchangeStudent extends Person {
  private final String homeUniversity;
  private String visaStatus;

    ExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus){
    super(id, fullName);
    this.homeUniversity = homeUniversity;
    this.visaStatus = visaStatus;
    }

    public String getHomeUniversity(){ return homeUniversity;}
    public String getVisaStatus() { return visaStatus;       }
}

class TeachingAssistant extends Person {
  private String assignedCourse;
  private double tuitionBalance = 0.0;
  private double monthlyStipend = 0.0;

  TeachingAssistant(String id, String fullName, String assignedCourse){
    super(id, fullName);
    this.assignedCourse = assignedCourse;
  }

  public String getAssignedCourse(){ return assignedCourse;}
  public double getTuitionBalance(){ return tuitionBalance;}
  public double getMonthlyStipend(){ return monthlyStipend;}
}

class ExternalAuditor extends Person {
  private String organization;
  private ArrayList<String> auditedCourses = new ArrayList<>();
  private double flatFeeBalance = 0.0;

  ExternalAuditor(String id, String fullName, String organization){
    super(id, fullName);
    this.organization = organization;
  }
  public String getOrganization(){ return organization; }
  //missing arrayList not sure how to do that
  public double getFlatFeeBalance(){ return flatFeeBalance;}
}
