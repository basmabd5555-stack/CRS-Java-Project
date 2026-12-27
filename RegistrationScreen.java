
package crsapp;

import java.util.List;
import java.util.Scanner;




public class RegistrationScreen {
    private final Scanner scanner;
    private final RegistrationControl regControl;

    public RegistrationScreen(Scanner scanner) {
        this.scanner = scanner;
        this.regControl = new RegistrationControl();
    }

    public void displayAvailableCourses() {
        List<CourseSection> sections = regControl.getAvailableSections();
        System.out.println("\n------------------ AVAILABLE COURSE SECTIONS ------------------");
        System.out.printf("%-8s %-10s %-28s %-4s %-18s %-8s %-8s%n",
                "SecID", "Code", "Course Name", "CH", "Time", "Seats", "Status");
        System.out.println("---------------------------------------------------------------------------------------");
        for (CourseSection sec : sections) {
            Course c = regControl.getCourseDetails(sec.getCourseCode());
            String name = (c != null) ? c.getCourseName() : "Unknown";
            int ch = (c != null) ? c.getCreditHours() : 0;
            String seats = sec.getEnrolledStudentIds().size() + "/" + sec.getMaxCapacity();
            System.out.printf("%-8s %-10s %-28s %-4d %-18s %-8s %-8s%n",
                    sec.getSectionId(), sec.getCourseCode(), name, ch, sec.getScheduleTime(), seats, sec.getStatus());
        }
        System.out.println("---------------------------------------------------------------------------------------");
    }

    public void handleRegisterCourse(Student student) {
        displayAvailableCourses();
        System.out.print("Enter Section ID to register (e.g., SEC101) or '0' to cancel: ");
        String sectionId = scanner.nextLine().trim();
        if ("0".equals(sectionId)) return;

        String result = regControl.registerForSection(student, sectionId);
        System.out.println("\n>> " + result + "\n");
    }

    public void handleDropCourse(Student student) {
        displayStudentSchedule(student);
        if (student.getEnrolledSectionIds().isEmpty()) return;

        System.out.print("Enter Section ID to drop (or '0' to cancel): ");
        String sectionId = scanner.nextLine().trim();
        if ("0".equals(sectionId)) return;

        String result = regControl.dropSection(student, sectionId);
        System.out.println("\n>> " + result + "\n");
    }

    public void displayStudentSchedule(Student student) {
        List<CourseSection> schedule = regControl.getStudentSchedule(student);
        System.out.println("\n================== MY SEMESTER SCHEDULE ==================");
        System.out.println("Student: " + student.getFullName() + " | ID: " + student.getUserId());
        if (schedule.isEmpty()) {
            System.out.println("No courses currently registered.");
        } else {
            System.out.printf("%-8s %-10s %-28s %-4s %-18s %-8s%n",
                    "SecID", "Code", "Course Name", "CH", "Schedule", "Room");
            System.out.println("-------------------------------------------------------------------------------");
            for (CourseSection sec : schedule) {
                Course c = regControl.getCourseDetails(sec.getCourseCode());
                System.out.printf("%-8s %-10s %-28s %-4d %-18s %-8s%n",
                        sec.getSectionId(), sec.getCourseCode(),
                        (c != null ? c.getCourseName() : ""),
                        (c != null ? c.getCreditHours() : 0),
                        sec.getScheduleTime(), sec.getLocation());
            }
            System.out.println("-------------------------------------------------------------------------------");
            System.out.println("Total Registered Courses: " + schedule.size()
                    + " | Total Credit Hours: " + regControl.calculateStudentCredits(student)
                    + "/" + student.getMaxCreditHours());
        }
        System.out.println("==========================================================\n");
    }
}
        
        

   

