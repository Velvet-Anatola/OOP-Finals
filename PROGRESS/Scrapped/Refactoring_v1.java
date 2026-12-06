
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
  private boolean cleared;

  Person (String id, String fullName){
    this.id = id;
    this.fullName = fullName;
  }

}

class RegularUndergrad extends Person {
  private String program;
  private double discountRate;

  RegularUndergrad(String id, String fullName,String program){
    super(id, fullName);
    this.program = program;
  }
  

}


class GraduateStudent extends Person {
  private String thesisTopic;
  private double researchGrant = 0.0;
  
  GraduateStudent(String id, String fullName, String thesisTopic){
    super(id, fullName);
    this.thesisTopic = thesisTopic;
  }

}

class ExchangeStudent extends Person {
  private final String homeUniversity;
  private String visaStatus;

    ExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus){
    super(id, fullName);
    this.homeUniversity = homeUniversity;
    this.visaStatus = visaStatus;
    }
}

class TeachingAssistant extends Person {
  private String assignedCourse;
  private double tuitionBalance = 0.0;
  private double monthlyStipend = 0.0;

  TeachingAssistant(String id, String fullName, String assignedCourse){
    super(id, fullName);
    this.assignedCourse = assignedCourse;
  }
}

class ExternalAuditor extends Person {
  private String organization;
  private ArrayList<String> auditedCourses = new ArrayList<>();
  private double flatFeeBalance = 0.0;

  ExternalAuditor(String id, String fullName, String organization){
    super(id, fullName);
    this.organization = organization;
  }
}
