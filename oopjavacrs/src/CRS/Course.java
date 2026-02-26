package CRS;
import java.io.*;
import java.util.*;
public class Course implements Serializable{
// class including constructors, getters, and setters regarding courses.
	private static final long serialVersionUID = 123L;
	
	private ArrayList<String> registeredStudents;
	private String course_name, course_id,course_instructor, course_loc,section_num;
	private int max_stu, cur_num;
	
	public Course() {
        this.registeredStudents = new ArrayList<>();
    }
	
	public Course(String course_name, String course_id, int maxStudent, int currentStudents, ArrayList<String> nameList, String courseInstructor, String sectionNum, String courseLocation) {
		this.course_name = course_name;
		this.course_id = course_id;
		this.course_instructor = courseInstructor;
		this.section_num = sectionNum;
		this.course_loc = courseLocation;
		this.max_stu = maxStudent;
		this.cur_num = currentStudents;
		this.registeredStudents = nameList;
	}//constructor
	
	//below are getters/setters for encapsulation
	public String getCourse_name() {
		return this.course_name;
	}
	
	public void setCourse_name(String cn) {
		this.course_name = cn;
	}
	
	public String getCourse_id() {
		return this.course_id;
	}
	
	public void setCourse_id(String cid) {
		this.course_id = cid;
	}
	public String getCourse_instructor() {
		return this.course_instructor;
	}
	
	public void setCourse_instructor(String cinst) {
		this.course_instructor = cinst;
	}
	public int getMaxStudents() {
        return this.max_stu;
    }

    public void setMaxStudents(int maxStudents) {
        this.max_stu = maxStudents;
    }

    public int getCurrentStudents() {
        return cur_num;
    }

    public void setCurrentStudents(int currentStudents) {
        this.cur_num = currentStudents;
    }
    
    public String getCourseSectionNumber() {
        return section_num;
    }

    public void setCourseSectionNumber(String courseSectionNumber) {
        this.section_num = courseSectionNumber;
    }

    public String getCourseLocation() {
        return course_loc;
    }

    public void setCourseLocation(String courseLocation) {
        this.course_loc = courseLocation;
    }
    
    public ArrayList<String> getRegisteredStudents() {
        return registeredStudents;
    }

    public void setRegisteredStudents(ArrayList<String> registeredStudents) {
        this.registeredStudents = registeredStudents;
    }
	
	public String report() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Course Name: ").append(course_name).append(" (").append(course_id).append(")\n");
		sb.append("  Registrated: ").append(cur_num).append("\n");
		sb.append("  Maximum Number of Student: ").append(max_stu);
		
		return sb.toString();
	} //used in admin, when long string output regarding course is needed.
	
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Course Name: ").append(course_name).append(" (").append(course_id).append(")\n");
		sb.append("  Instructor: ").append(course_instructor);
		sb.append(" | Section: ").append(section_num);
		sb.append(" | Location: ").append(course_loc).append("\n");
		sb.append("  Registration: ").append(cur_num).append(" / ").append(max_stu);
		
		if (cur_num >= max_stu) {
		    sb.append(" (FULL)");
		}
		
		return sb.toString();
	} //more detailed info about class. used in displayAllCourses(), et cetera.
}
