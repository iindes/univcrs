package CRS;

import java.util.*;

public interface AdminAction {
//interface for Admin class. has signatures for methods in Admin class.
	boolean CreateNewCourse(String course_name, String course_id, int maxStudent, int currentStudents, 
			ArrayList<String> nameList, String courseInstructor, String sectionNum, String courseLocation);
	boolean DeleteCourse(String course_name, String course_id);
	boolean EditCourse(String course_name, String course_id);
	void DisplayInfo(String course_id);
	boolean RegisterStudent(String fn, String ln);
	void viewAllCourse();
	void viewAllFull();
	void writeFullFile();
	void displayNameOfCourse(String course_id);
	void displayCourseOfStu(String fn, String ln);
	void sortCourses();
}
