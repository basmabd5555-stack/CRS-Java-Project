
package crsapp;

import java.util.List;
import java.util.Scanner;


public class RosterScreen {
    private final Scanner scanner;
        private final CourseControl courseControl;
 
        public RosterScreen(Scanner scanner) {
            this.scanner = scanner;
            this.courseControl = new CourseControl();
        }

   
        
        public void handleRequestRoster(Professor professor) {
            List<CourseSection> mySections = courseControl.getProfessorSections(professor.getUserId());
            System.out.println("\n------------------ YOUR ASSIGNED SECTIONS ------------------");
            if (mySections.isEmpty()) {
                System.out.println("No sections assigned.");
                return;
            }
            for (CourseSection sec : mySections) {
                Course c = courseControl.getCourse(sec.getCourseCode());
                System.out.println(sec.getSectionId() + " | " + sec.getCourseCode() + " - "
                        + (c != null ? c.getCourseName() : "") + " | Enrolled: "
                        + sec.getEnrolledStudentIds().size() + "/" + sec.getMaxCapacity());
            }
            System.out.print("\nEnter Section ID to print class roster: ");
            String sectionId = scanner.nextLine().trim();
 
            List<Student> roster = courseControl.getSectionRoster(sectionId);
            System.out.println("\n================== CLASS ROSTER (" + sectionId.toUpperCase() + ") ==================");
            if (roster.isEmpty()) {
                System.out.println("No students enrolled in this section yet.");
            } else {
                System.out.printf("%-12s %-24s %-22s%n", "Student ID", "Student Name", "Major");
                System.out.println("------------------------------------------------------------");
                for (Student s : roster) {
                    System.out.printf("%-12s %-24s %-22s%n", s.getUserId(), s.getFullName(), s.getMajor());
                }
            }
            System.out.println("============================================================\n");
        }
}
