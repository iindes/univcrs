package CRS;
import java.util.*;

import java.io.*;
import java.lang.Thread;


public class CRSystem {
//the main code.
	private static ArrayList<Course> main_courselist = new ArrayList<>();
	private static ArrayList<Student> students = new ArrayList<>();
//place to store course/student info before permanently saving
	
	private static final String cSaved = "courses.ser"; 
	private static final String studSaved = "students.ser"; 
	private static final String CSV_FILE = "YNamDataStrHW1/MyUniversityCourses.csv";
	
	private static User currUser = null;
	
	private static final String ADMIN_USERNAME = "Admin";
	private static final String ADMIN_PASSWORD = "Admin001";
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		init();
		while (true) {
//first menu shown
            System.out.println("\n--- Y. Nam Univ. C. R. S. ---");
            System.out.println("Hit 1 for Student, 2 for Admin, 0 for Exit");
            System.out.println("New Student? Hit 3 to make a new student account.");
            
            try {
                int status = scan.nextInt();
                scan.nextLine();
                
                if (status == 0) {
                    save();
                    System.out.println("Your Progress is saved. Quitting...");
                    break;
                }
                else if (status == 1) {
                    studLogIn(scan);
                    if (currUser != null) {
                        studMenu(scan);
                    }
                }
                else if (status == 2) {
                    adminLogIn(scan);
                    if (currUser != null) {
                        adminMenu(scan);
                    }
                }
                else if (status == 3) {
                	createStudAcct();
                }
                else {
                    System.out.println("Invalid Input, hit either 1, 2, 3, or 0...");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please enter a number.");
                scan.nextLine(); // Clear the buffer
            }
        }
		
	}
	
	private static void init() {
        // De-serialization
        try {
            System.out.print("Wait.");
            Thread.sleep(500);
            System.out.print(".");
            Thread.sleep(500);
            System.out.println(".");
            
            // Load Courses
            try (FileInputStream cFileIn = new FileInputStream(cSaved);
                ObjectInputStream cIn = new ObjectInputStream(cFileIn)) {
            	main_courselist = (ArrayList<Course>) cIn.readObject();
            }
            
            // Load Students
            try (FileInputStream studFileIn = new FileInputStream(studSaved);
                ObjectInputStream studIn = new ObjectInputStream(studFileIn)) {
            	students = (ArrayList<Student>) studIn.readObject();
            }
            
            System.out.println("Initialisation complete. Data loaded from binary files.");
            
        } catch (IOException | ClassNotFoundException | InterruptedException ioe) {
            // First launch or files not found
        	ArrayList<Course> courses = new ArrayList<>();
            ArrayList<Student> student = new ArrayList<>();
            initComSepVal(CSV_FILE); // Load from CSV
            System.out.println("Welcome! Initialized from CSV/empty state.");
        }
    }
	
	
	
	
	
	public static ArrayList<Course> getMainCourseList() {
		return main_courselist;
	}
	
	public static ArrayList<Student> getAllStudents() {
		return students;
	}
	
	public static void setMainCourseList(ArrayList<Course> courselist) {
		main_courselist = courselist;
	}
	
	public static void displayAllCourses() {
		if (main_courselist == null || main_courselist.isEmpty()) {
			System.out.println("No courses currently available.");
			return;
		}
		else {
			System.out.println("--- ALL COURSES ---");

			for (Course n : main_courselist) {
				System.out.println(n.toString());
			}
		}
	}
	
	public static int findIndex(String course_id) {
		if (main_courselist == null) return -1;
		for (int i = 0; i < main_courselist.size(); i++) {
			if (main_courselist.get(i).getCourse_id().equalsIgnoreCase(course_id)) {
				return i;
			}
		}
		return -1;
	}
	
	private static void save() {
        // Serialisation
        try {
            System.out.print("Wait.");
            Thread.sleep(500);
            System.out.print(".");
            Thread.sleep(500);
            System.out.println(".");
//purely decorative loading screen

            try (FileOutputStream cFileOut = new FileOutputStream(cSaved);
                   ObjectOutputStream cOut = new ObjectOutputStream(cFileOut)) {
                   cOut.writeObject(main_courselist);
               }
            
            try (FileOutputStream studFileOut = new FileOutputStream(studSaved);
                 ObjectOutputStream studOut = new ObjectOutputStream(studFileOut)) {
                studOut.writeObject(students);
            }
            
            System.out.println("Data Saved. You may now quit the program safely.");
        } catch (IOException | InterruptedException ioe) {
            System.err.println("ERROR during saving: " + ioe.getMessage());
        }
    }



	private static void initComSepVal(String filename) {
//first-time run c. s. v. initialisation method
		String li;
		try (BufferedReader buff = new BufferedReader (new FileReader(filename))) {
			buff.readLine();
			while ((li = buff.readLine()) != null) {
				String[] vals = li.split(",");
				if (vals.length != 0) {
					Course course = new Course(vals[0],vals[1],Integer.parseInt(vals[2]),
							0,new ArrayList<String>(),vals[5],vals[6],vals[7]);
					main_courselist.add(course);
				}
			}
		} catch (IOException ioe) {
			System.out.println("ERROR. Contact I. T. Team for Assistance.");
		}
	}

    private static void studLogIn(Scanner scanner) {
        int lockCount = 0;
        
        while (lockCount < 4) {
//safety measure.
            System.out.println("Enter ID");
            String id = scanner.nextLine();
            System.out.println("Enter P. W.");
            String pw = scanner.nextLine();
            
            Student s = studVeri(id, pw);
            
            if (s != null) {
                try {
                    currUser = s;
                    System.out.print("Logging in.");
                    Thread.sleep(500);
                    System.out.print(".");
                    Thread.sleep(500);
                    System.out.println(".");
                    System.out.println("Welcome, " + s.getFirstName()+"!");
                    return; // Exit login loop upon success
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                lockCount++;
                System.out.println("Try Again. Attempts remaining: " + (4 - lockCount));
                if (lockCount >= 4) {
                    System.out.println("Too many attempts. Contact I. T. Team for assistance.");
                }
            }
        }
    }

    private static Student studVeri(String id, String pw) {
//check if username and pw is correct
        for (Student s: students) {
            if (s.getUsername().equals(id) && s.getPassword().equals(pw)) {
                return s;
            }
        }
        return null;
    }

    private static void adminLogIn(Scanner scanner) {
        System.out.println("Enter ID");
        String id = scanner.nextLine();
        System.out.println("Enter P. W.");
        String pw = scanner.nextLine();

        if (id.equals(ADMIN_USERNAME) && pw.equals(ADMIN_PASSWORD)) {
//using private, final variables rather than just explicitly stating them
            try {
                currUser = new Admin(ADMIN_USERNAME, ADMIN_PASSWORD, "Admin", "User");
                System.out.println("Logging in.");
                Thread.sleep(500);
                System.out.println(".");
                Thread.sleep(500);
                System.out.println(".");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else {
            System.out.println("Try Again. Invalid credentials.");
        }
    }
    
    private static void studMenu(Scanner scanner) {
        Student student = (Student) currUser;
        while (currUser != null && currUser instanceof Student) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("Choose one of the following to proceed:");
            System.out.println("1. View All Courses");
            System.out.println("2. View All Courses - Not Full");
            System.out.println("3. Register");
            System.out.println("4. Withdraw");
            System.out.println("5. View My Courses");
            System.out.println("6. Log Out");
            System.out.print("Enter your choice: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        ((Student) currUser).viewAllCourses();
                        
                        break;
                    case 2:
                        ((Student) currUser).ViewAllCourseNotFULL();
                        
                        break;
                    case 3:
                        ((Student) currUser).RegisterCourse();
                        
                        break;
                    case 4:
                        ((Student) currUser).WithdrawCourse();
                        
                        break;
                    case 5:
                        ((Student) currUser).ViewRegistered();
                        
                        break;
                    case 6:
                        currUser = null;
                        save();
                        System.out.println("Logged out successfully.");
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number from 1 to 6.");
                }
            } catch (java.util.InputMismatchException ime) {
                System.out.println("Invalid Input, hit either 1 thru 6...");
                scanner.nextLine();
            }
        }
    }

    private static void adminMenu(Scanner scanner) {
        Admin admin = (Admin) currUser;
        while (currUser != null && currUser instanceof Admin) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("Choose one of the following to proceed:");
            System.out.println(" *** COURSE MGMT *** ");
            System.out.println("1. Create New Course");
            System.out.println("2. Delete Course");
            System.out.println("3. Edit Course");
            System.out.println("4. Display Course Info");
            System.out.println("5. Register Student");
            System.out.println(" *** REPORTS *** ");
            System.out.println("21. View All Course");
            System.out.println("22. View Full Course");
            System.out.println("23. Write Full Course List File");
            System.out.println("24. View Course's Students");
            System.out.println("25. View Student's Course");
            System.out.println("26. Sort Course - No. of Stud. Reg.");
            System.out.println(" *** *** *** ");
            System.out.println("0. Log Out");
            System.out.println("999. Reset all info");
            System.out.print("Enter your choice: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                    	System.out.println("Enter Course Name");
                    	String a1 = scanner.nextLine();
                    	System.out.println("Enter Course I. D.");
                    	String b1 = scanner.nextLine();
                    	System.out.println("Enter Max. No. of Stud.");
                    	int c1 = scanner.nextInt();
                    	scanner.nextLine();
                    	int d1 = 0;
                    	ArrayList<String> e1 = new ArrayList<>();
                    	System.out.println("Enter Course Instructor");
                    	String f1 = scanner.nextLine();
                    	System.out.println("Enter Section No.");
                    	String g1 = scanner.nextLine();
                    	System.out.println("Enter Section Location");
                    	String h1 = scanner.nextLine();
                        admin.CreateNewCourse(a1,b1,c1,d1,e1,f1,g1,h1);
                        break;
                    case 2:
                    	System.out.println("Enter Course Name");
                    	String a2 = scanner.nextLine();
                    	System.out.println("Enter Course I. D.");
                    	String b2 = scanner.nextLine();
                    	admin.DeleteCourse(a2,b2);
                        break;
                    case 3:
                    	System.out.println("Enter Course Name");
                    	String a3 = scanner.nextLine();
                    	System.out.println("Enter Course I. D.");
                    	String b3 = scanner.nextLine();
                        admin.EditCourse(a3,b3);
                        break;
                    case 4:
                    	System.out.println("Enter Course I. D.");
                    	String a4 = scanner.nextLine();
                        admin.DisplayInfo(a4);
                        
                        break;
                    case 5:
                    	System.out.println("Enter First Name");
                    	String a5 = scanner.nextLine();
                    	System.out.println("Enter Last Name");
                    	String b5 = scanner.nextLine();
                        admin.RegisterStudent(a5,b5);
                        break;
                    case 21:
                        admin.viewAllCourse();
                        
                        break;
                    case 22:
                        admin.viewAllFull();
                        
                        break;
                    case 23:
                        admin.writeFullFile();
                        
                        break;
                    case 24:
                    	System.out.println("Enter Course I. D.");
                    	String a24 = scanner.nextLine();
                        admin.displayNameOfCourse(a24);
                        
                        break;
                    case 25:
                    	System.out.println("Enter First Name");
                    	String a25 = scanner.nextLine();
                    	System.out.println("Enter Last Name");
                    	String b25 = scanner.nextLine();
                    	Student c25 = findStudByName(a25,b25);
                    	if (c25 != null) {
                    		admin.displayCourseOfStu(a25,b25);
                    	}
                    	else {
                    		System.out.println("Student not found.");
                    	}
                        break;
                    case 26:
                        admin.sortCourses();
                        
                        break;
                    case 0:
                        save();
                    	currUser = null;
                        
                        System.out.println("Logged out successfully.");
                        break;
                    case 999:
                    	/*
                    	reset();
                    	break;
                    	*/
                    	System.out.println("Feature not supported");
                    	break;
                    default:
                        System.out.println("Invalid choice. Please enter a valid menu number.");
                }
            } catch (java.util.InputMismatchException ime) {
                System.out.println("Invalid Input, hit a number...");
                scanner.nextLine();
            }
        }
    }
    
    public static Student findStudByName(String fn, String ln) {
        for (Student s : students) {
            if (s.getFirstName().equals(fn) && 
                s.getLastName().equals(ln)) {
                return s;
            }
        }
        return null;
    }
    
    public static void createStudAcct() {
//allows student to make one's account oneself.
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("Welcome to Y. Nam Univ. Enter an ID to use:");
    	String id = scanner.nextLine();
    	for (Student s: students) {
    		if (s.getUsername().equals(id)) {
    			System.out.println("Oops! Someone is using that one. Try again");
    			return;
    		}
    	}
    	System.out.println("Enter an P. W. to use:");
    	String pw = scanner.nextLine();
    	System.out.println("Enter Given Name");
    	String fn = scanner.nextLine();
    	System.out.println("Enter Surname");
    	String ln = scanner.nextLine();
    	
    	Student frosh = new Student(id,pw,fn,ln);
    	students.add(frosh);
    	System.out.println("Success. Now log in with your ID and P. W.");
    }

/* Tried to make a reset() feature... but realised that cSaved and studSaved are final.
    private static void reset() {
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("Hit \'yes\' to reset all info.");
    	String chk = scanner.nextLine();
    	if (chk == "yes") {
    		main_courselist.clear();
            students.clear();
            File cF = new File(cSaved);
            File sF = new File(studSaved);
            if (cF.delete() == true) {
            	System.out.println("Course Delete successful");
            }
            if (sF.delete() == true) {
            	System.out.println("Student Delete successful");
            }
            initComSepVal(CSV_FILE);
            System.exit(0);
    	}
    }
*/
}