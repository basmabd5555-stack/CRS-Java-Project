
package crsapp;

import java.util.List;
import java.util.Scanner;


public class StudentManagementScreen {
    private final Scanner scanner;
        private final StudentControl studentControl;
 
        public StudentManagementScreen(Scanner scanner) {
            this.scanner = scanner;
            this.studentControl = new StudentControl();
        }

   
        
        public void handleAddStudent() {
            System.out.println("\n------------------ ADD NEW STUDENT ------------------");
            System.out.print("Enter Student ID (e.g., 120230099): ");
            String studentId = scanner.nextLine();
            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();
            System.out.print("Enter Major: ");
            String major = scanner.nextLine();
            System.out.print("Assign Username: ");
            String username = scanner.nextLine();
            System.out.print("Assign Password (min 4 chars): ");
            String password = scanner.nextLine();
 
            String result = studentControl.registerStudent(studentId, username, password, fullName, major);
            System.out.println("\n>> " + result + "\n");
        }
        
        public void displayAllStudents() {
            List<Student> students = studentControl.getAllStudents();
            System.out.println("\n------------------ REGISTERED STUDENTS ------------------");
            System.out.printf("%-12s %-22s %-22s %-12s%n", "Student ID", "Full Name", "Major", "Username");
            System.out.println("------------------------------------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-12s %-22s %-22s %-12s%n",
                        s.getUserId(), s.getFullName(), s.getMajor(), s.getUsername());
            }
            System.out.println("------------------------------------------------------------------------\n");
        }
}
