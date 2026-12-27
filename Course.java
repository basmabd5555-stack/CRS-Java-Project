
package crsapp;


public class Course {
    private  String courseCode;
    private  String courseName;
    private  int creditHours;
    private  String department;
 
    public Course(String courseCode, String courseName, int creditHours, String department) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.creditHours = creditHours;
        this.department = department;
    }
 
    public String getCourseCode() { 
        return courseCode; 
    }
    public String getCourseName() { 
        return courseName;
    }
    public int getCreditHours() {
        return creditHours; 
    }
    public String getDepartment() { 
        return department;
    }
 
    @Override
    public String toString() {
        return courseCode + " - " + courseName + " (" + creditHours + " CH)";
    }
      }
