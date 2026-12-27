// Name: Abdallah Basem Redwan
// ID: 120256088
package crsapp;

import java.io.IOException;
import java.util.Scanner;


public class CRSApp {

   
    public static void main(String[] args) throws IOException {
         DatabaseManager.getInstance();
 
        Scanner scanner = new Scanner(System.in);
        LoginScreen loginScreen = new LoginScreen(scanner);
        MainMenuScreen mainMenuScreen = new MainMenuScreen(scanner);
 
        boolean running = true;
        while (running) {
            User authenticatedUser = loginScreen.displayLogin();
            if (authenticatedUser == null) {
                running = false;
            } else {
                mainMenuScreen.showMenuForUser(authenticatedUser);
            }
        }
 
        System.out.println("Thank you for using the Course Registration System. Goodbye!");
        scanner.close();
    }
    }
    

