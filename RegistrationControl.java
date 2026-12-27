
package crsapp;

import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;




import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

public class RegistrationControl {
    private DatabaseManager db;

    public RegistrationControl() {
        DatabaseManager instance = null;
        try {
            instance = DatabaseManager.getInstance();
        } catch (IOException e) {
            System.out.println("[RegistrationControl Error] " + e.getMessage());
        }
        this.db = instance;
    }

    public List<CourseSection> getAvailableSections() {
        if (db == null) {
            return Collections.emptyList();
        }
        return db.getAllSections();
    }

    public Course getCourseDetails(String courseCode) {
        if (db == null || courseCode == null) {
            return null;
        }
        return db.findCourseByCode(courseCode.trim().toUpperCase());
    }

    public int calculateStudentCredits(Student student) {
        if (db == null || student == null) {
            return 0;
        }
        int totalCredits = 0;
        for (String secId : student.getEnrolledSectionIds()) {
            CourseSection sec = db.findSectionById(secId);
            if (sec != null) {
                Course c = db.findCourseByCode(sec.getCourseCode());
                if (c != null) {
                    totalCredits += c.getCreditHours();
                }
            }
        }
        return totalCredits;
    }

    public String registerForSection(Student student, String sectionId) {
        if (db == null) {
            return "ERROR: Database is not initialized.";
        }
        if (student == null || sectionId == null || sectionId.trim().isEmpty()) {
            return "ERROR: Invalid student or Section ID.";
        }

        CourseSection section = db.findSectionById(sectionId.trim().toUpperCase());
        if (section == null) {
            return "ERROR: Section ID '" + sectionId + "' not found.";
        }
        if (!section.isOpen()) {
            return "ERROR: Section " + section.getSectionId() + " is currently " + section.getStatus() + " (No seats available).";
        }
        if (student.getEnrolledSectionIds().contains(section.getSectionId())) {
            return "ERROR: You are already enrolled in section " + section.getSectionId() + ".";
        }
        for (String enrolledId : student.getEnrolledSectionIds()) {
            CourseSection existing = db.findSectionById(enrolledId);
            if (existing != null && existing.getCourseCode().equals(section.getCourseCode())) {
                return "ERROR: You are already registered for course " + section.getCourseCode() + ".";
            }
        }
        if (student.getEnrolledSectionIds().size() >= student.getMaxCourses()) {
            return "ERROR: Maximum limit of " + student.getMaxCourses() + " courses per semester exceeded.";
        }

        Course course = db.findCourseByCode(section.getCourseCode());
        int currentCredits = calculateStudentCredits(student);
        if (course != null && (currentCredits + course.getCreditHours()) > student.getMaxCreditHours()) {
            return "ERROR: Selected course exceeds the permitted credit hours (" + student.getMaxCreditHours() + " CH).";
        }

        boolean added = section.addStudent(student.getUserId());
        if (!added) {
            return "ERROR: Could not add student to section.";
        }

        student.addSectionId(section.getSectionId());
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String recordId = "REC-" + System.currentTimeMillis();
        db.saveRegistrationRecord(new RegistrationRecord(recordId, student.getUserId(), section.getSectionId(), timestamp));

        String courseTitle = (course != null) ? course.getCourseName() : section.getCourseCode();
        return "SUCCESS: Registered in " + section.getSectionId() + " (" + courseTitle
                + "). Confirmation recorded & billing notification queued.";
    }

    public String dropSection(Student student, String sectionId) {
        if (db == null) {
            return "ERROR: Database is not initialized.";
        }
        if (student == null || sectionId == null || sectionId.trim().isEmpty()) {
            return "ERROR: Invalid student or Section ID.";
        }

        String normalizedId = sectionId.trim().toUpperCase();
        if (!student.getEnrolledSectionIds().contains(normalizedId)) {
            return "ERROR: You are not enrolled in section '" + normalizedId + "'.";
        }

        CourseSection section = db.findSectionById(normalizedId);
        if (section != null) {
            section.removeStudent(student.getUserId());
        }
        student.removeSectionId(normalizedId);
        db.removeRegistrationRecord(student.getUserId(), normalizedId);

        return "SUCCESS: Dropped section " + normalizedId + " from your schedule.";
    }

    public List<CourseSection> getStudentSchedule(Student student) {
        if (db == null || student == null) {
            return Collections.emptyList();
        }
        List<CourseSection> schedule = new ArrayList<>();
        for (String secId : student.getEnrolledSectionIds()) {
            CourseSection sec = db.findSectionById(secId);
            if (sec != null) {
                schedule.add(sec);
            }
        }
        return schedule;
    }
}
