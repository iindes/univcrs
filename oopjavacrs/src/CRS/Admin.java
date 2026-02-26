package CRS;
import java.util.*;
import java.io.*;

public class Admin extends User implements AdminAction {
//class includes methods used in admin menu.
	private static final long serialVersionUID = 123L;
	
	public Admin(String un, String pw, String fn, String ln ){
        super(un, pw, fn, ln);
    } //constructor

    public boolean CreateNewCourse(String course_name, String course_id, int maxStudent, 
    		int currentStudents, ArrayList<String> nameList, String courseInstructor, 
    		String sectionNum, String courseLocation){
        ArrayList<Course> allCourse = CRSystem.getMainCourseList();
        Course x = new Course(course_name, course_id, maxStudent, currentStudents, 
        		nameList, courseInstructor,  sectionNum,  courseLocation);
        if (!allCourse.contains(x)){
        	allCourse.add(x);
            CRSystem.setMainCourseList(allCourse);
            return true;
        }
        return false;
    } //create new course, check if same course already exists

    public boolean checkLogIn(String id, String pw) {
    	return this.username.equals(username) && this.password.equals(password);
    } // abstract method from User

    public boolean DeleteCourse(String course_name, String course_id){
        ArrayList<Course> allCourse = CRSystem.getMainCourseList();
        if (CRSystem.findIndex(course_id) != -1){
            allCourse.remove(CRSystem.findIndex(course_id));
            CRSystem.setMainCourseList(allCourse);
            return true;
        }
        return false;
    } //delete course, checks course i. d.

    public boolean EditCourse(String course_name, String course_id){
        System.out.print("What do you want to change? (Choose Below) ");
        System.out.print("1. Maximum Students.");
        System.out.print("2. Current Students.");
        System.out.print("3. Registered Student List.");
        System.out.print("4. Course Instructor.");
        System.out.print("5. Course Section Number.");
        System.out.print("6. Course Location.");
        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();

        ArrayList<Course> allCourse = CRSystem.getMainCourseList();
        int index = CRSystem.findIndex(course_id);
        Course currentCourse = allCourse.get(index);

        if (ans == 1) {
        	System.out.print("What is the new maximum student number of the course? ");
        	currentCourse.setMaxStudents(sc.nextInt());
        }
        else if (ans == 2) {
        	System.out.print("What is the new current student number of the course? ");
        	currentCourse.setCurrentStudents(sc.nextInt());
        }
        else if (ans == 3) {
        	ArrayList<String> arr = new ArrayList<>();
        	System.out.print("What is the new student list of the course? ");
        	for(int i = 0; i < arr.size(); i++) {
        		arr.set(i, sc.next());
        	}
        	currentCourse.setRegisteredStudents(arr);
        }
        else if (ans == 4) {
        	System.out.print("What is the new instructor of the course? ");
        	currentCourse.setCourse_instructor(sc.next());
        }
        else if (ans == 5) {
        	System.out.print("What is the new course section number of the course? ");
        	currentCourse.setCourseSectionNumber(sc.next());
        }
        else if (ans == 6) {
        	System.out.print("What is the new course location of the course? ");
        	currentCourse.setCourseLocation(course_id);
        }
        else {
        	System.out.print("Unacceptable input, please enter integer 1-6 next time!");
        	return false;
        }
        System.out.print("Successfully changed the element, see you next time :)");
        return true;
    } // can edit specific parts of course
    

    public void DisplayInfo(String course_id) {
    	ArrayList<Course> allCourse = CRSystem.getMainCourseList();
        int index = CRSystem.findIndex(course_id);
        Course currentCourse = allCourse.get(index);
        
        System.out.print(currentCourse);
    } // shows course info when course i. d. is given.
    
    
    public boolean RegisterStudent(String fn, String ln) {
    	ArrayList<Student> allStudent = CRSystem.getAllStudents();
    	for(Student s : allStudent) {
    		if(s.getFirstName().equals(fn) && s.getLastName().equals(ln)) {
    			System.out.print("The student is in the list, no need to register.");
    			return false;
    		}
    	}
    	Student x = new Student(null, null, fn, ln);
    	allStudent.add(x);
    	return true;
    } //make new student account. i added another way (createStudAcct in CRSystem) too.
    

    public void viewAllCourse() {
    	ArrayList<Course> allCourse = CRSystem.getMainCourseList();
    	for(Course course : allCourse) {
    		System.out.println(course.report());
    	}
    }
    
    
	public void viewAllFull() {
    	ArrayList<Course> allCourse = CRSystem.getMainCourseList();
    	for(Course course : allCourse) {
	    	  if(course.getCurrentStudents() == course.getMaxStudents()) {
	    		  System.out.println(course.getCourse_name());
	    	  }
	      }
    }
    

    public void writeFullFile() {
    	ArrayList<Course> allCourse = CRSystem.getMainCourseList();
		try {
		      FileWriter myWriter = new FileWriter("FullCourseNameList.txt");
		      for(Course course : allCourse) {
		    	  if(course.getCurrentStudents() == course.getMaxStudents()) {
				      myWriter.write(course.getCourse_name());
		    	  }
		      }
		      myWriter.close();
		      System.out.println("Successfully wrote to the file.");
		    } catch (IOException e) {
		      System.out.println("An error occurred. No File Output");
		      e.printStackTrace();
		    }
    }//writes a file with a list of full course. same loc. as the csv file.
    
    public void displayNameOfCourse(String course_id) {
    	ArrayList<Course> allCourse = CRSystem.getMainCourseList();
    	int index = CRSystem.findIndex(course_id);
        Course currentCourse = allCourse.get(index);
        System.out.println(currentCourse.getRegisteredStudents());
    }
    

	public void displayCourseOfStu(String fn, String ln) {
    	Student stud = CRSystem.findStudByName(fn,ln);
    	if(stud != null) {
    		stud.ViewRegistered();
    	}
        //System.out.print("Cannot find student in school.");
    }
    
	public void sortCourses() {
		ArrayList<Course> allCourse = CRSystem.getMainCourseList();
		if (allCourse == null) {
			System.out.println("There are no courses... Go make one.");
		}
		Collections.sort(allCourse, Comparator.comparingInt(Course::getCurrentStudents).reversed());
		for (Course c : CRSystem.getMainCourseList()) {
			System.out.println(c.report());
		}
    }
    
    
}
