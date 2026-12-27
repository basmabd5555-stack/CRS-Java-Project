
package crsapp;

import java.util.List;




import java.io.IOException;
import java.util.List;

public class StudentControl {
    private DatabaseManager db;

    public StudentControl() {
        DatabaseManager instance = null;
        try {
            instance = DatabaseManager.getInstance();
        } catch (IOException e) {
            System.out.println("[StudentControl Error] " + e.getMessage());
        }
        this.db = instance;
    }

    public String registerStudent(String studentId, String username, String password, String fullName, String major) {
        if (db == null) {
            return "ERROR: Database is not initialized.";
        }
        if (studentId == null || studentId.trim().isEmpty()
                || username == null || username.trim().isEmpty()
                || password == null || password.length() < 4
                || fullName == null || fullName.trim().isEmpty()
                || major == null || major.trim().isEmpty()) {
            return "ERROR: All fields are required and password must be at least 4 characters.";
        }

        Student newStudent = new Student(
                studentId.trim(), username.trim(), password.trim(), fullName.trim(), major.trim()
        );

        boolean saved = db.saveNewStudent(newStudent);
        if (!saved) {
            return "ERROR: A student with this Student ID or Username already exists.";
        }
        return "SUCCESS: Student " + fullName + " (ID: " + studentId + ") registered successfully.";
    }

    public List<Student> getAllStudents() {
        if (db == null) {
            return java.util.Collections.emptyList();
        }
        return db.getAllStudents();
    }
}
