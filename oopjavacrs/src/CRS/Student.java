
package CRS;

import java.util.*;

public class Student extends User implements StudentAction{
//class includes methods used in Student's menu.
	
	private static final long serialVersionUID = 123L;
	
	private ArrayList<Course> course_list= new ArrayList<Course>();
	public Student(String un, String pw, String fn, String ln) {
        super(un, pw, fn, ln);
    }
	
	public boolean checkLogIn(String id, String pw) {
    	return this.username.equals(username) && this.password.equals(password);
    } //from abstract class
	
	public void viewAllCourses() {
		ArrayList<Course> courseList = CRSystem.getMainCourseList();
		if (courseList == null) {
			System.out.println("No available courses. Come back later...");
		}
		System.out.println("Here is the list of ALL courses...");
		for (Course course1: courseList) {
			System.out.println("Course Name: "+ course1.getCourse_name());
			System.out.println("Course I. D.: "+ course1.getCourse_id());
			System.out.println("Max. Cap. of Stud.: "+ course1.getMaxStudents());
			System.out.println("Currently Enrolled: "+ course1.getCurrentStudents());
			System.out.println("Course Instructor: "+ course1.getCourse_instructor());
			System.out.println("Course Section No.: "+ course1.getCourseSectionNumber());
			System.out.println("Course Location: "+ course1.getCourseLocation());
       }
    }
	
	public void ViewAllCourseNotFULL() {
		ArrayList<Course> courseList = CRSystem.getMainCourseList();
		if (courseList == null) {
			System.out.println("No available courses. Come back later...");
		}
		System.out.println("Here is the list of courses with space...");
		for (Course course2: courseList) {
			if (course2.getCurrentStudents() != course2.getMaxStudents()) {
				System.out.println("Course Name: "+ course2.getCourse_name());
				System.out.println("Course I. D.: "+ course2.getCourse_id());
				System.out.println("Max. Cap. of Stud.: "+ course2.getMaxStudents());
				System.out.println("Currently Enrolled: "+ course2.getCurrentStudents());
				System.out.println("Course Instructor: "+ course2.getCourse_instructor());
				System.out.println("Course Section No.: "+ course2.getCourseSectionNumber());
				System.out.println("Course Location: "+ course2.getCourseLocation());
			}
		}

	}
	
    public void RegisterCourse () {
    	Scanner scanner = new Scanner(System.in);
    	ArrayList<Course> allC = CRSystem.getMainCourseList();
    	System.out.println("Hit the \"Course I. D.\" of the course to register... WARNING: Case Sensitive");
    	String cid = scanner.nextLine();
    	int i = CRSystem.findIndex(cid);
    	if (i == -1) {
    		System.out.println("Course not found.");
    		return;
    	}
    	Course course = allC.get(i);
    	String full = this.getFirstName() + " " + this.getLastName();
    	
    	if (course.getMaxStudents() == course.getCurrentStudents()) {
    		System.out.println("Course is full. Pray for one of your colleagues to unregister a course...");
    	}
    	else if (course.getRegisteredStudents().contains(full)) {
    		System.out.println("You are already registered.");
    	}
    	else {
    		course.getRegisteredStudents().add(full);
    		course.setCurrentStudents(course.getCurrentStudents() + 1);
    		this.course_list.add(course);
    		System.out.println("You are now registered in class: "+course.getCourse_id()+": "+course.getCourse_name());
    	}
    }
    	
    
    public boolean WithdrawCourse () {
    	Scanner scanner = new Scanner(System.in);
    	ArrayList<Course> allC = CRSystem.getMainCourseList();
    	System.out.println("Hit the \"Course I. D.\" of the course to withdraw... WARNING: Case Sensitive");
    	String cid = scanner.nextLine();
    	int i = CRSystem.findIndex(cid);
    	if (i == -1) {
    		System.out.println("Course not found.");
    		return false;
    	}
    	Course course = allC.get(i);
    	String full = this.getFirstName() + " " + this.getLastName();
    	
    	System.out.println("Are you sure withdrawing "+ course.getCourse_id() + " " + course.getCourse_name() + "? Hit \"yes\" to proceed...");
        String dbchk = scanner.nextLine();
        
        if (!dbchk.equals("yes")) {
            System.out.println("Withdrawal cancelled.");
            return false;
        }
        
        if (course.getRegisteredStudents().contains(full)) {
            course.getRegisteredStudents().remove(full);
            course.setCurrentStudents(course.getCurrentStudents() - 1);
            this.course_list.remove(course); 
            
            System.out.println("Withdrawal Success.");
            return true;
        }
        else {
            System.out.println("You were not registered in the course in the first place.");
            return false;
        }
    }
    
    public void ViewRegistered() {
    	System.out.println("Here is the list of your registered courses:");
    	
    	ArrayList<Course> allC = CRSystem.getMainCourseList();
    			
    	boolean check = false;
    	String studentFullName = this.getFirstName() + " " + this.getLastName();
    	for (Course course: allC) {
    		if (course.getRegisteredStudents().contains(studentFullName)) {
    			System.out.println("Course Name: " + course.getCourse_name());
    			System.out.println("Course I. D.: " + course.getCourse_id());
    			System.out.println("Course Instructor: "+course.getCourse_instructor());
    			System.out.println("Course Loc.: "+course.getCourseLocation());
    			check = true;
    		}
    	}
    	if (check == false) {
    		System.out.println("No registered course found.");
    	}
    }
    

}