
package crsapp;

import java.util.ArrayList;
import java.util.List;


public class CourseSection {
    private final String sectionId;
        private  String courseCode;
        private  String professorId;
        private  String scheduleTime;
        private  String location;
        private  int maxCapacity;
        private String status; // OPEN, CLOSED, CANCELED
        private  List<String> enrolledStudentIds;
 
        public CourseSection(String sectionId, String courseCode, String professorId,String scheduleTime, String location, int maxCapacity){
            
            this.sectionId = sectionId;
            this.courseCode = courseCode;
            this.professorId = professorId;
            this.scheduleTime = scheduleTime;
            this.location = location;
            this.maxCapacity = maxCapacity;
            this.status = "OPEN";
            this.enrolledStudentIds = new ArrayList<>();
        }
 
        public String getSectionId() { 
            return sectionId; 
        }
        public String getCourseCode() { 
            return courseCode;
        }
        public String getProfessorId() { 
            return professorId;
        }
        public String getScheduleTime() { 
            return scheduleTime; 
        }
        public String getLocation() {
            return location; 
        }
        public int getMaxCapacity() { 
            return maxCapacity;
        }
        public String getStatus() {
            return status; 
        }
        public List<String> getEnrolledStudentIds() {
            return enrolledStudentIds; 
        }
 
        public boolean isOpen() {
            return "OPEN".equals(status) && enrolledStudentIds.size() < maxCapacity;
        }
 
        public boolean addStudent(String studentId) {
            if (!isOpen() || enrolledStudentIds.contains(studentId)) {
                return false;
            }
            enrolledStudentIds.add(studentId);
            if (enrolledStudentIds.size() >= maxCapacity) {
                status = "CLOSED";
            }
            return true;
        }
 
        public boolean removeStudent(String studentId) {
            boolean removed = enrolledStudentIds.remove(studentId);
            if (removed && "CLOSED".equals(status) && enrolledStudentIds.size() < maxCapacity) {
                status = "OPEN";
            }
            return removed;
        }
 
        public void cancelSection() {
            this.status = "CANCELED";
        }
}
