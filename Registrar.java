
package crsapp;


public class Registrar extends User{
    private String officeName;
    
    public Registrar(String userId, String username, String password, String fullName, String officeName) {
        super(userId, username, password, fullName, "REGISTRAR");
        this.officeName = officeName;
        }
    
    public String getOfficeName() {
        return officeName; 
    }
  @Override
  public String getDashboardTitle(){
      return "Registrar Porctal -" + getFullName() + "(" +officeName + ")";
  }
}
