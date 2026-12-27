
package crsapp;


class AuthControl {

   private  DatabaseManager db;

  
    
    public AuthControl(){
        DatabaseManager instance = null;
        try{
           instance =  DatabaseManager.getInstance();
        }catch(Exception e){
            System.out.println("[AuthControl Error] "+e.getMessage());
        }
        this.db = instance;
    }
    
    public User authenticate(String username , String password){
        if(username == null || password==null || username.trim().isEmpty()){
            return null;
        }
        User user = db.findUserByUsername(username.trim());
        if(user != null && user.verifyPassword(password)){
            return user;
        }
        return null;
    }
    
   
   

 
    
}
