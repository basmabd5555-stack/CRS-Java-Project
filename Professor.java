
package crsapp;


public class Professor extends User{
    private final String department;
 
    public Professor(String userId, String username, String password, String fullName, String department) {
        super(userId, username, password, fullName, "PROFESSOR");
        this.department = department;
    }
 
    public String getDepartment() { 
        return department; 
    }

    @Override
    public String getDashboardTitle() {
         return "Prefessor Portal - Dr. " + getFullName() + "(" + department +")";
    }
    
    
}
