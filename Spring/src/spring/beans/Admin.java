/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spring.beans;


public class Admin {
private String AdminID;
private String Password;
private String NewPassword;
private String ConformNewPassword;

    public Admin() {
    }

    public Admin(String AdminID, String Password) {
        this.AdminID = AdminID;
        this.Password = Password;
    }
    

    /**
     * @return the AdminID
     */
    public String getAdminID() {
        return AdminID;
    }

    /**
     * @param AdminID the AdminID to set
     */
    public void setAdminID(String AdminID) {
        this.AdminID = AdminID;
    }

    /**
     * @return the Password
     */
    public String getPassword() {
        return Password;
    }

    /**
     * @param Password the Password to set
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getNewPassword() {
        return NewPassword;
    }

    public void setNewPassword(String NewPassword) {
        this.NewPassword = NewPassword;
    }

    public String getConformNewPassword() {
        return ConformNewPassword;
    }

    public void setConformNewPassword(String ConformNewPassword) {
        this.ConformNewPassword = ConformNewPassword;
    }
        
}
