/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spring.beans;

/**
 *
 * @author Admin
 */
public class Complain {
    private String ID;
    private String Complain;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getComplain() {
        return Complain;
    }

    public void setComplain(String Complain) {
        this.Complain = Complain;
    }

    public Complain(String ID, String Complain) {
        this.ID = ID;
        this.Complain = Complain;
    }

    public Complain() {
    }
    
}
