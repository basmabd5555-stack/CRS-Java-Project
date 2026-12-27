
package crsapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class DatabaseManager {
    private static DatabaseManager instance = null;
 
        private static final String DATA_DIR = "data";
        private static final String STUDENTS_FILE = DATA_DIR + File.separator + "students.csv";
        private static final String REGISTRATIONS_FILE = DATA_DIR + File.separator + "registrations.csv";
 
        private  Map<String, User> usersByUsername;
        private  Map<String, Student> studentsById;
        private  Map<String, Course> coursesByCode;
        private  Map<String, CourseSection> sectionsById;
        private  List<RegistrationRecord> registrationRecords;
 
        private DatabaseManager() throws IOException {
            this.usersByUsername = new HashMap<>();
            this.studentsById = new HashMap<>();
            this.coursesByCode = new HashMap<>();
            this.sectionsById = new HashMap<>();
            this.registrationRecords = new ArrayList<>();
            initializeStorage();
        }
 
        public static DatabaseManager getInstance() throws IOException {
            if (instance == null) {
                instance = new DatabaseManager();
            }
            return instance;
        }
 
        private void initializeStorage() throws IOException {
            File dir = new File(DATA_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            seedCoreStaffAndCourses();
            loadStudentsFromFile();
            loadRegistrationsFromFile();
        }
 
        private void seedCoreStaffAndCourses() {
            Registrar reg = new Registrar("REG01", "registrar", "reg123", "Ahmad Al-Masri", "Admission & Registration");
            Professor prof1 = new Professor("PROF01", "alashqar", "prof123", "Abdelkareem Alashqar", "Software Engineering");
            Professor prof2 = new Professor("PROF02", "salem", "prof123", "Salem Hassan", "Computer Science");
 
            usersByUsername.put(reg.getUsername(), reg);
            usersByUsername.put(prof1.getUsername(), prof1);
            usersByUsername.put(prof2.getUsername(), prof2);
 
            Course c1 = new Course("CSCI2313", "Software Engineering", 3, "Computer Science");
            Course c2 = new Course("CSCI2304", "Data Structures", 3, "Computer Science");
            Course c3 = new Course("CSCI2308", "Database Systems", 3, "Computer Science");
            Course c4 = new Course("WDMM3314", "Web and Multimedia Engineering", 3, "Software Development");
            Course c5 = new Course("MATH1301", "Discrete Mathematics", 3, "Mathematics");
 
            coursesByCode.put(c1.getCourseCode(), c1);
            coursesByCode.put(c2.getCourseCode(), c2);
            coursesByCode.put(c3.getCourseCode(), c3);
            coursesByCode.put(c4.getCourseCode(), c4);
            coursesByCode.put(c5.getCourseCode(), c5);
 
            sectionsById.put("SEC101", new CourseSection("SEC101", "CSCI2313", "PROF01", "Sun/Tue 09:00-10:30", "IT-201", 30));
            sectionsById.put("SEC102", new CourseSection("SEC102", "CSCI2304", "PROF02", "Mon/Wed 10:30-12:00", "IT-105", 25));
            sectionsById.put("SEC103", new CourseSection("SEC103", "CSCI2308", "PROF02", "Sun/Tue 11:00-12:30", "IT-204", 25));
            sectionsById.put("SEC104", new CourseSection("SEC104", "WDMM3314", "PROF01", "Mon/Wed 13:00-14:30", "IT-302", 20));
            sectionsById.put("SEC105", new CourseSection("SEC105", "MATH1301", "PROF02", "Sat/Mon 08:00-09:30", "SCI-101", 2));
        }
 
        private void loadStudentsFromFile() throws FileNotFoundException, IOException {
            File file = new File(STUDENTS_FILE);
            if (!file.exists()) {
                Student s1 = new Student("120230001", "abdullah", "stu123", "Abdullah Student", "Software Engineering");
                Student s2 = new Student("120230002", "omar", "stu123", "Omar Khaled", "Computer Science");
                addStudentInMemory(s1);
                addStudentInMemory(s2);
                saveAllStudentsToFile();
                return;
            }
 
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        Student s = new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim(), parts[4].trim());
                        addStudentInMemory(s);
                    }
                }
            }        }
 
        private void loadRegistrationsFromFile() {
            File file = new File(REGISTRATIONS_FILE);
            if (!file.exists()) return;
 
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        RegistrationRecord rec = new RegistrationRecord(
                                parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()
                        );
                        registrationRecords.add(rec);
                        Student s = studentsById.get(rec.getStudentId());
                        CourseSection sec = sectionsById.get(rec.getSectionId());
                        if (s != null && sec != null) {
                            s.addSectionId(sec.getSectionId());
                            sec.addStudent(s.getUserId());
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("[DB Error] Failed to load registrations: " + e.getMessage());
            }
        }
 
        private void addStudentInMemory(Student student) {
            studentsById.put(student.getUserId(), student);
            usersByUsername.put(student.getUsername(), student);
        }
 
        public boolean saveNewStudent(Student student) {
            if (studentsById.containsKey(student.getUserId()) || usersByUsername.containsKey(student.getUsername())) {
                return false;
            }
            addStudentInMemory(student);
            saveAllStudentsToFile();
            return true;
        }
 
        private void saveAllStudentsToFile() {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(STUDENTS_FILE))) {
                for (Student s : studentsById.values()) {
                    writer.write(s.toCsvLine());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("[DB Error] Failed to save students: " + e.getMessage());
            }
        }
 
        public void saveRegistrationRecord(RegistrationRecord record) {
            registrationRecords.add(record);
            saveAllRegistrationsToFile();
        }
 
        public void removeRegistrationRecord(String studentId, String sectionId) {
            registrationRecords.removeIf(r -> r.getStudentId().equals(studentId) && r.getSectionId().equals(sectionId));
            saveAllRegistrationsToFile();
        }
 
        private void saveAllRegistrationsToFile() {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(REGISTRATIONS_FILE))) {
                for (RegistrationRecord rec : registrationRecords) {
                    writer.write(rec.toCsvLine());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("[DB Error] Failed to save registrations: " + e.getMessage());
            }
        }
 
        public User findUserByUsername(String username) { 
            return usersByUsername.get(username);
        }
        public Student findStudentById(String studentId) {
            return studentsById.get(studentId);
        }
        public List<Student> getAllStudents() { 
            return new ArrayList<>(studentsById.values());
        }
        public Course findCourseByCode(String courseCode) {
            return coursesByCode.get(courseCode);
        }
        public CourseSection findSectionById(String sectionId) {
            return sectionsById.get(sectionId); 
        }
        public List<CourseSection> getAllSections() {
            return new ArrayList<>(sectionsById.values());
        }
 
        public List<CourseSection> getSectionsByProfessor(String professorId) {
            List<CourseSection> result = new ArrayList<>();
            for (CourseSection sec : sectionsById.values()) {
                if (sec.getProfessorId().equals(professorId)) {
                    result.add(sec);
                }
            }
            return result;
        }
}
