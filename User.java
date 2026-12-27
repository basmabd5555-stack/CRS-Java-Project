// Name: Abdallah Basem Redwan
// ID: 120256088

package crsapp;


public abstract class User {
    private  String userId;
    private  String username;
    private  String password;
    private  String fullName;
    private  String role;
    
    public User(String userId, String username, String password, String fullName, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        }
    
     public String getUserId() { 
         return userId;
    }
     
        public String getUsername() { 
            return username; 
    }
        
        public String getPassword() { 
            return password;
        }
        
        public String getFullName() { 
            return fullName;
        }
        
        public String getRole() { 
            return role;
        }
 
        public boolean verifyPassword(String inputPassword) {
            return this.password != null && this.password.equals(inputPassword);
        }
 
        public abstract String getDashboardTitle();
    }

