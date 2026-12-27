
package crsapp;

import java.util.List;
import java.util.ArrayList;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CourseControl {
    private DatabaseManager db;

    public CourseControl() {
        DatabaseManager instance = null;
        try {
            instance = DatabaseManager.getInstance();
        } catch (IOException e) {
            System.out.println("[CourseControl Error] " + e.getMessage());
        }
        this.db = instance;
    }

    public List<CourseSection> getProfessorSections(String professorId) {
        if (db == null || professorId == null) {
            return Collections.emptyList();
        }
        return db.getSectionsByProfessor(professorId);
    }

    public Course getCourse(String courseCode) {
        if (db == null || courseCode == null) {
            return null;
        }
        return db.findCourseByCode(courseCode.trim().toUpperCase());
    }

    public List<Student> getSectionRoster(String sectionId) {
        if (db == null || sectionId == null || sectionId.trim().isEmpty()) {
            return Collections.emptyList();
        }
        List<Student> roster = new ArrayList<>();
        CourseSection section = db.findSectionById(sectionId.trim().toUpperCase());
        if (section == null) {
            return roster;
        }

        for (String stuId : section.getEnrolledStudentIds()) {
            Student s = db.findStudentById(stuId);
            if (s != null) {
                roster.add(s);
            }
        }
        return roster;
    }
}
