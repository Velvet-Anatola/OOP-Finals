import java.util.ArrayList;  //OKAY NA TO GUYS
import java.util.List;
import java.util.Scanner;



public class UniversitySystemv2 {

    private static ArrayList<UniversityEntityOperations> database = new ArrayList<>();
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
            switch (choice){
            // MASSIVE IF-ELSE BLOCKS & NAIVE DOWNCASTING EVERYWHERE
            case "1": listRecords(); break; //done
            case "2": registration();break; // id checking issue
            case "3":  // I think this doesn't need to be changed
                UniversityEntityOperations entity = selectEntity();
                if (entity != null) {
                    System.out.print("Course Code (e.g., IT202): ");
                    String code = scanner.nextLine();
                    System.out.print("Units: ");
                    int units = Integer.parseInt(scanner.nextLine());
                    entity.enrollCourse(code, units);
                }
            break;
            case "4": { //DONE
                UniversityEntityOperations entity4 = selectEntity();
                if (entity4 != null) {
                    double initialDue = entity4.calculateTuitionOrStipend();
                    System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
					if (entity4 instanceof GraduateStudent) {
                            System.out.println("Grant Amount: PHP " + getResearchGrant());
                        }
                    System.out.print("Apply Grant/Discount? (y/n): ");
                    String answer = scanner.nextLine();
                    if (answer.equalsIgnoreCase("y")) {
                        if (entity4 instanceof GraduateStudent) {
                            System.out.print("Enter flat research grant in PHP: ");
                        } else if (entity4 instanceof ExternalAuditor) {
                            System.out.print("Enter partner discount rate (e.g., 0.20 for 20%): ");
                            ExternalAuditor check = (ExternalAuditor)entity4;
                            double val = Double.parseDouble(scanner.nextLine());
                            check.applyScholarshipOrGrant(val);
                            System.out.println("[ASSESSMENT] Updated Amount: PHP " + check.getFlatFeeBalance());
                            break;
                        } else if (entity4 instanceof TeachingAssistant) {
                            System.out.print("[ERROR] Scholarship or grant not applicable. ");
                            break;
                        }else {
                            System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
                        }
                        double val = Double.parseDouble(scanner.nextLine());
                        entity4.applyScholarshipOrGrant(val);
                        System.out.println("[ASSESSMENT] Updated Amount: PHP "
                                + entity4.calculateTuitionOrStipend());
                    }
                }
                break;
            }
            case "5": {  //DONE
                UniversityEntityOperations entity5 = selectEntity();

                if (entity5 != null) {
                    System.out.print("Enter Payment Amount (PHP): ");
                    double amt = Double.parseDouble(scanner.nextLine());
                    if (amt > 0) {
                        entity5.processPayment(amt);
                    } else {
                        System.out.println("[ERROR] Invalid payment amount.");
                    }
                }
                break;
            }

            case "6": {  //DONE
                UniversityEntityOperations entity6 = selectEntity();
                if (entity6 != null) {
                    entity6.issueTranscriptOrRecord();
                    entity6.approveClearance();
                }
                break;
            }
            case "7": //I think its done
              UniversityEntityOperations target = selectEntity();
                if (target != null) {
              System.out.println(target.getSpecialUpdateMenu());
              System.out.println("Option: ");
              String option = scanner.nextLine();
		          System.out.print("Update: ");
                  String value = scanner.nextLine();
		          target.updateSpecialAttribute(option, value);
                }
            break;
            case "0":
                running = false;
                System.out.println("Shutting down University Legacy System...");
            break;
            default:
                System.out.println("Invalid option.");
            } //switch closing bracket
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
      }else if (database.contains(id)){ //this is a logic error // original conditional: else if (id.contains(id)) | new conditional calls arraylist contains function, referencing database where all entities are stored
        System.out.println("[NOTICE] ID number already exists in the system");
        return;
      }
      UniversityEntityOperations entity = createEntity(type,id,name);
      entity.registerToSystem();
      database.add(entity);
    }

private static UniversityEntityOperations createEntity(String type, String id, String name) {

    switch (type) {
        case "1":
            System.out.print("Course: ");
            String course = scanner.nextLine();
            return new RegularUndergrad(id, name, course);

        case "2":
            System.out.print("Thesis Topic: ");
            String thesisTopic = scanner.nextLine();
            return new GraduateStudent(id, name, thesisTopic);

        case "3":
            System.out.print("Home University: ");
            String homeUniversity = scanner.nextLine();
            System.out.print("Visa Status: ");
            String visaStatus = scanner.nextLine();
            return new ExchangeStudent(id, name, homeUniversity, visaStatus);

        case "4":
            System.out.print("Assigned Course: ");
            String assignedCourse = scanner.nextLine();
            return new TeachingAssistant(id, name, assignedCourse);

        default:
            System.out.print("Enter External Organization: ");
            String org = scanner.nextLine();
            return new ExternalAuditor(id, name, org);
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
        int idx;
        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        try {idx = Integer.parseInt(scanner.nextLine()); 
            
        } catch (Exception e) {
            System.out.println("Invalid input.");
            idx = Integer.parseInt(scanner.nextLine());
        }
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }
  }
