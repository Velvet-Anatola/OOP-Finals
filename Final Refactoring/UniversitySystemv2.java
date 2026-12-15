import java.util.ArrayList;  //OKAY NA TO GUYS
import java.util.List;
import java.util.Scanner;



public class UniversitySystemv2 {

	private static ArrayList<UniversityEntity> database = new ArrayList<>();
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
			switch (choice) {
			case "1":
				listRecords();
				break;
			case "2":
				registration();
				break;
			case "3":
				UniversityEntity entity = selectEntity();
				if (entity != null) {
					if (entity instanceof CourseEnrollment) {
						System.out.print("Course Code (e.g., IT202): ");
						String code = scanner.nextLine().trim();
						System.out.print("Units: ");
						int units = Integer.parseInt(scanner.nextLine());
						((CourseEnrollment)entity).enrollCourse(code, units);
					}
					else {
						System.out.print("[ERROR] Not Applicable to this Account");
					}
				}
				break;
			case "4":
				UniversityEntity entity4 = selectEntity();
				if (entity4 != null) {
					if (entity4 instanceof CourseEnrollment) {
						if (entity4.getCourses().isEmpty()) {
							System.out.print("[ERROR] No enrolled course found");
						} else {
							((Record)entity4).issueTranscriptOrRecord();
							System.out.print("Course Code (e.g., IT202): ");
							String code = scanner.nextLine().trim();
							if (code.isEmpty()) {
								System.out.println("[ERROR] Course code cannot be empty.");
							} else {
								((CourseEnrollment)entity4).dropCourse(code);
							}
						}
					} else {
						System.out.print("[ERROR] Not Applicable to this Account");
					}
				}
				break;
			case "5":
				UniversityEntity entity5 = selectEntity();
				if (entity5 != null) {
					double initialDue = ((Billing)entity5).calculateTuitionOrStipend();
					System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
					if (entity5 instanceof GraduateStudent) {
						GraduateStudent grad = (GraduateStudent) entity5;
						System.out.println("Grant Amount: PHP " + grad.getResearchGrant());
					}
					System.out.print("Apply Grant/Discount? (y/n): ");
					String answer = scanner.nextLine();
					if (answer.equalsIgnoreCase("y")) {
						if (entity5 instanceof GraduateStudent) {
							System.out.print("Enter flat research grant in PHP: ");
							double val = Double.parseDouble(scanner.nextLine());
							((Grant)entity5).applyGrant(val);
							break;
						} else if (entity5 instanceof TeachingAssistant) {
							System.out.print("[ERROR] Scholarship or Grant not applicable. ");
							break;
						} else if (entity5 instanceof ExternalAuditor) {
							System.out.print("[ERROR] Scholarship or Grant not applicable. ");
							break;
						} else {
							System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
						}
						double val = Double.parseDouble(scanner.nextLine());
						((Scholarship)entity5).applyScholarship(val);
						System.out.println("[ASSESSMENT] Updated Amount: PHP "
						                   + ((Billing)entity5).calculateTuitionOrStipend());
					}
				}
				break;
			case "6":
				UniversityEntity entity6 = selectEntity();
				if (entity6 != null) {
					((Billing)entity6).calculateTuitionOrStipend();
					if (entity6 instanceof GraduateStudent) {
						System.out.print("Use Grant as payment?(y/n): ");
						String option = scanner.nextLine();
						if (option.equalsIgnoreCase("y")) {
							((GraduateStudent)entity6).useGrant();
						}
					}
					if (entity6.getBalance() <= 0){
					    System.out.println("Total Balance: " + entity6.getBalance());
						break;
					}

					System.out.print("Enter Payment Amount (PHP): ");
					double amt = Double.parseDouble(scanner.nextLine());
					if (amt > 0) {
						((Billing)entity6).processPayment(amt);
					} else {
						System.out.println("[ERROR] Invalid payment amount.");
					}
				}
				break;


			case "7":
				UniversityEntity entity7 = selectEntity();
				if (entity7 != null) {
					((Billing)entity7).calculateTuitionOrStipend();
					((Record)entity7).issueTranscriptOrRecord();
					((Clearance)entity7).approveClearance();
				}
				break;

			case "8":
				UniversityEntity target = selectEntity();
				if (target != null) {
					System.out.println(((SpecialUpdate)target).getSpecialUpdateMenu());
					System.out.print("Option: ");
					String option = scanner.nextLine();
					System.out.print("Update: ");
					String value = scanner.nextLine();
					((SpecialUpdate)target).updateSpecialAttribute(option, value);
				}
				break;
			case "0":
				running = false;
				System.out.println("Shutting down University Legacy System...");
				break;
			default:
				System.out.println("Invalid option.");
			}
		}
		scanner.close();
	}

	private static void mainMenu() {
		System.out.println("\n=======================================================");
		System.out.println("        UNIVERSITY ENROLLMENT & BILLING SYSTEM ");
		System.out.println("=======================================================");
		System.out.println("1. List All Registered Records");
		System.out.println("2. Register New Person");
		System.out.println("3. Enroll Course");
		System.out.println("4. Drop Course");
		System.out.println("5. Assess Tuition / Billing & Apply Grant");
		System.out.println("6. Process Payment");
		System.out.println("7. View Official Record & Check Clearance");
		System.out.println("8. Special Administrative Update");
		System.out.println("0. Exit System");
		System.out.print("Select option: ");
	}

	private static boolean checkID(String id) {
		for (int i = 0; i < database.size(); i++) {
			UniversityEntity idcheck = database.get(i);
			if (idcheck.getId().equals(id)) {
				return true;
			}
		}
		return false;
	}

	private static void registration() {
		System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
		String type = scanner.nextLine();
		if (!type.matches("[1-5]")) {
			System.out.println("[ERROR] Invalid Input ");
			return;
		}
		System.out.print("Enter ID: ");
		String id = scanner.nextLine();

		System.out.print("Enter Full Name: ");
		String name = scanner.nextLine();

		if (id.isEmpty() || name.isEmpty()) {
			System.out.println("[NOTICE] ID or Name cannot be empty");
			return;
		} else if (checkID(id)) {
			System.out.println("[NOTICE] ID number already exists in the system");
			return;
		}
		UniversityEntity entity = createEntity(type,id,name);
		entity.registerToSystem();
		database.add(entity);
	}

	private static UniversityEntity createEntity(String type, String id, String name) {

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

	private static void listRecords() {
		for (int i = 0; i < database.size(); i++) {
			System.out.println(i + ": " + database.get(i).getRecordSummary());
		}
	}

	public static UniversityEntity selectEntity() {
		if (database.isEmpty()) {
			System.out.println("[ERROR] No records available.");
			return null;
		}
		listRecords();
		int idx;
		System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
		try {
			idx = Integer.parseInt(scanner.nextLine());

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
