

package crsapp;

import java.util.ArrayList;
import java.util.List;


public  class Student extends User {
    
    private final String major;
    private final int maxCourses;
    private final int maxCreditHours;
    private final List<String> enrolledSectionIds;
 
    public Student(String userId, String username, String password, String fullName, String major) {
        super(userId, username, password, fullName, "STUDENT");
        this.major = major;
        this.maxCourses = 5;
        this.maxCreditHours = 18;
        this.enrolledSectionIds = new ArrayList<>();
        }
 
    public String getMajor() { 
        return major; 
    }
    public int getMaxCourses() { 
        return maxCourses;
    }
    public int getMaxCreditHours() { 
        return maxCreditHours;
    }
    public List<String> getEnrolledSectionIds() { 
        return enrolledSectionIds; 
    }
 
    public void addSectionId(String sectionId) {
        if (!enrolledSectionIds.contains(sectionId)) {
            enrolledSectionIds.add(sectionId);
        }
    }
        
    public boolean removeSectionId(String sectionId) {
        return enrolledSectionIds.remove(sectionId);
    }

    @Override
    public String getDashboardTitle() {
        return "Student Portal - " + getFullName() + " (" + major + ")";
    }
    
    public String toCsvLine() {
        return String.join(",", getUserId(), getUsername(), getPassword(), getFullName(), major);
        }
    }

