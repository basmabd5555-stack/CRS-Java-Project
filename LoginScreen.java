
package crsapp;

import java.util.Scanner;


public class LoginScreen {
    private  Scanner scanner;
        private final AuthControl authControl;
 
        public LoginScreen(Scanner scanner) {
            this.scanner = scanner;
            this.authControl = new AuthControl();
        }

   
        
        public User displayLogin() {
            System.out.println("====================================================");
            System.out.println("    ISLAMIC UNIVERSITY OF GAZA - CRS SYSTEM");
            System.out.println("         Course Registration System (v1.0)");
            System.out.println("====================================================");
            System.out.println("Demo Accounts:");
            System.out.println("  Student   -> username: abdullah  | password: stu123");
            System.out.println("  Registrar -> username: registrar | password: reg123");
            System.out.println("  Professor -> username: alashqar  | password: prof123");
            System.out.println("----------------------------------------------------");
            int attempts = 0;
            while (attempts < 3) {
                System.out.print("Username (or type 'exit' to quit): ");
                String username = scanner.nextLine();
                if ("exit".equalsIgnoreCase(username.trim())) {
                    return null;
                }
                System.out.print("Password: ");
                String password = scanner.nextLine();
 
                User user = authControl.authenticate(username, password);
                if (user != null) {
                    System.out.println("\n[OK] Welcome, " + user.getFullName() + " [" + user.getRole() + "]!\n");
                    return user;
                }
                attempts++;
                System.out.println("[!] Invalid username or password. Attempts left: " + (3 - attempts) + "\n");
            }
            System.out.println("[!] Too many failed login attempts. Returning to start.");
            return null;
 
}
        
        
        
        
}
