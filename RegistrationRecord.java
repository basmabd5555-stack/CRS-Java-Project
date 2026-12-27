
package crsapp;


public class RegistrationRecord {
   private final String recordId;
        private String studentId;
        private String sectionId;
        private String timestamp;
 
        public RegistrationRecord(String recordId, String studentId, String sectionId, String timestamp) {
            this.recordId = recordId;
            this.studentId = studentId;
            this.sectionId = sectionId;
            this.timestamp = timestamp;
        }
 
        public String getRecordId() { 
            return recordId; 
        }
        public String getStudentId() {
            return studentId; 
        }
        public String getSectionId() {
            return sectionId; 
        }
        public String getTimestamp() {
            return timestamp; 
        }
 
        public String toCsvLine() {
            return String.join(",", recordId, studentId, sectionId, timestamp);
        } 
}
