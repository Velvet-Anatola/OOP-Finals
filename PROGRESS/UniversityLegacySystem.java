import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class UniversityLegacySystem {

    public static ArrayList<UniversityEntityOperations> database = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new ExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        boolean running = true;

        while (running) {

            mainMenu();
            String choice = scanner.nextLine();

            // MASSIVE IF-ELSE BLOCKS & NAIVE DOWNCASTING EVERYWHERE
            if (choice.equals("1")) {         listRecords(); } //done
             else if (choice.equals("2")) { registration(); } // id checking issue
             else if (choice.equals("3")) { // I think this doesn't need to be changed
                UniversityEntityOperations entity = selectEntity();
                if (entity != null) {
                    System.out.print("Course Code (e.g., IT202): ");
                    String code = scanner.nextLine();
                    System.out.print("Units: ");
                    int units = Integer.parseInt(scanner.nextLine());
                    entity.enrollCourse(code, units);
                }
            } else if (choice.equals("4")) {
                UniversityEntityOperations entity = selectEntity();
                if (entity != null) {
                    double initialDue = entity.calculateTuitionOrStipend();
                    System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
                    System.out.print("Apply Grant/Discount? (y/n): ");
                    if (scanner.nextLine().equalsIgnoreCase("y")) {
                        // Inconsistent parameter behavior exposed to caller!
                        if (entity instanceof GraduateStudent) {
                            System.out.print("Enter flat research grant in PHP: ");
                        } else {
                            System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
                        }
                        double val = Double.parseDouble(scanner.nextLine());
                        entity.applyScholarshipOrGrant(val);
                        System.out.println("[ASSESSMENT] Updated Amount: PHP " + entity.calculateTuitionOrStipend());
                    }
                }
            } else if (choice.equals("5")) {
                UniversityEntityOperations entity = selectEntity();
                if (entity != null) {
                    System.out.print("Enter Payment Amount (PHP): ");
                    double amt = Double.parseDouble(scanner.nextLine());
                    entity.processPayment(amt);
                }
            } else if (choice.equals("6")) {
                UniversityEntityOperations entity = selectEntity();
                if (entity != null) {
                    entity.issueTranscriptOrRecord();
                    entity.approveClearance();
                }
            } else if (choice.equals("7")) {
                System.out.print("Enter Record Index to modify special attribute: ");
                int idx = Integer.parseInt(scanner.nextLine());
                UniversityEntityOperations target = database.get(idx);

                System.out.println("1. Update Thesis Topic (Grad Only)");
                System.out.println("2. Update Visa Status (Exchange Only)");
                System.out.println("3. Update Stipend Amount (TA Only)");
                String sub = scanner.nextLine();

                if (sub.equals("1")) {
                    GraduateStudent grad = (GraduateStudent) target;
                    System.out.print("New Thesis Topic: ");
                    grad.thesisTopic = scanner.nextLine();
                    System.out.println("Updated successfully.");
                } else if (sub.equals("2")) {
                    InternationalExchangeStudent ex = (InternationalExchangeStudent) target;
                    System.out.print("New Visa Status: ");
                    ex.visaStatus = scanner.nextLine();
                    System.out.println("Updated successfully.");
                } else if (sub.equals("3")) {
                    TeachingAssistant ta = (TeachingAssistant) target;
                    System.out.print("New Monthly Stipend: ");
                    ta.monthlyStipend = Double.parseDouble(scanner.nextLine());
                    System.out.println("Updated successfully.");
                }
            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Shutting down University Legacy System...");
            } else {
                System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

private static void mainMenu(){
            System.out.println("\n=======================================================");
            System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)  ");
            System.out.println("=======================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll Course");
            System.out.println("4. Assess Tuition / Billing & Apply Grant");
            System.out.println("5. Process Payment");
            System.out.println("6. View Official Record & Check Clearance");
            System.out.println("7. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");
    }



   private static void registration(){
      System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
      String type = scanner.nextLine();
      if (!type.matches("[1-5]")){
         System.out.println("[ERROR] Invalid Input ");
        return;
      }

      System.out.print("Enter ID: ");
      String id = scanner.nextLine();
      
      System.out.print("Enter Full Name: ");
      String name = scanner.nextLine();
      
      if (id.isEmpty() || name.isEmpty()){
        System.out.println("[NOTICE] ID or Name cannot be empty");
        return;
      }else if (id.contains(id)){ //this is a logic error
        System.out.println("[NOTICE] ID number already exists in the system");
        return;
      }
      UniversityEntityOperations entity = createEntity(type,id,name);
      entity.registerToSystem();
      database.add(entity);
    }

    private static UniversityEntityOperations createEntity(String type, String id, String name){ // I think this needs to be double checked. it returns the specific type depending on the entered number
        switch (type){
          case "1": 
            System.out.print("Course: ");
            String course = scanner.nextLine();
            return new RegularUndergrad(id,name,course);
          break;
          case "2":
            System.out.print("Thesis Topic: ");
            String thesisTopic = scanner.nextLine();
            return new GraduateStudent(id,name,thesisTopic);
          break;
          case "3":
            System.out.print("Home University: ");
            String homeUniversity = scanner.nextLine();
            System.out.print("Visa Status: ");
            String visaStatus = scanner.nextLine();
            return new ExchangeStudent(id,name,homeUniversity,visaStatus);
          break;
          case "4":
            System.out.print("Assigned Course: ");
            String assignedCourse = scanner.nextLine();
            return new TeachingAssistant(id,name,assignedCourse);
          break;
          default:
            System.out.print("Enter External Organization: ");
            String org = scanner.nextLine();
            return new ExternalAuditor(id,name,org);
        }
    }

    private static void listRecords(){ 
         for (int i = 0; i < database.size(); i++) {
            System.out.println(i + ": " + database.get(i).getRecordSummary());
        }
    }


    public static UniversityEntityOperations selectEntity() {
       if (database.isEmpty()) {
            System.out.println("[ERROR] No records available.");
            return null;
        }
        listRecords();
        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }
}
