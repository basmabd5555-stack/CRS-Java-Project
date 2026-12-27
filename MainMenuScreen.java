
package crsapp;

import java.util.Scanner;


public class MainMenuScreen {
     private final Scanner scanner;
        private final RegistrationScreen registrationScreen;
        private final StudentManagementScreen studentManagementScreen;
        private final RosterScreen rosterScreen;
 
        public MainMenuScreen(Scanner scanner) {
            this.scanner = scanner;
            this.registrationScreen = new RegistrationScreen(scanner);
            this.studentManagementScreen = new StudentManagementScreen(scanner);
            this.rosterScreen = new RosterScreen(scanner);
        }

   
 
        public void showMenuForUser(User user) {
            if (user instanceof Student) {
                showStudentMenu((Student) user);
            } else if (user instanceof Registrar) {
                showRegistrarMenu((Registrar) user);
            } else if (user instanceof Professor) {
                showProfessorMenu((Professor) user);
            }
        }
 
        private void showStudentMenu(Student student) {
            boolean active = true;
            while (active) {
                System.out.println("=== " + student.getDashboardTitle() + " ===");
                System.out.println("1. View Available Courses");
                System.out.println("2. Register for a Course");
                System.out.println("3. Drop a Course");
                System.out.println("4. Print Semester Schedule");
                System.out.println("5. Logout");
                System.out.print("Select an option: ");
                String choice = scanner.nextLine().trim();
 
                switch (choice) {
                    case "1": registrationScreen.displayAvailableCourses(); break;
                    case "2": registrationScreen.handleRegisterCourse(student); break;
                    case "3": registrationScreen.handleDropCourse(student); break;
                    case "4": registrationScreen.displayStudentSchedule(student); break;
                    case "5": active = false; System.out.println("Logged out successfully.\n"); break;
                    default:  System.out.println("[!] Invalid option. Please choose 1-5.\n");
                }
            }
        }
 
        private void showRegistrarMenu(Registrar registrar) {
            boolean active = true;
            while (active) {
                System.out.println("=== " + registrar.getDashboardTitle() + " ===");
                System.out.println("1. Register New Student (Add Student)");
                System.out.println("2. View All Registered Students");
                System.out.println("3. View All Course Sections");
                System.out.println("4. Logout");
                System.out.print("Select an option: ");
                String choice = scanner.nextLine().trim();
 
                switch (choice) {
                    case "1": studentManagementScreen.handleAddStudent(); break;
                    case "2": studentManagementScreen.displayAllStudents(); break;
                    case "3": registrationScreen.displayAvailableCourses(); break;
                    case "4": active = false; System.out.println("Logged out successfully.\n"); break;
                    default:  System.out.println("[!] Invalid option. Please choose 1-4.\n");
                }
            }
        }
 
        private void showProfessorMenu(Professor professor) {
            boolean active = true;
            while (active) {
                System.out.println("=== " + professor.getDashboardTitle() + " ===");
                System.out.println("1. Request Class Roster");
                System.out.println("2. Logout");
                System.out.print("Select an option: ");
                String choice = scanner.nextLine().trim();
 
                switch (choice) {
                    case "1": rosterScreen.handleRequestRoster(professor); break;
                    case "2": active = false; System.out.println("Logged out successfully.\n"); break;
                    default:  System.out.println("[!] Invalid option. Please choose 1-2.\n");
                }
            }
}
}
