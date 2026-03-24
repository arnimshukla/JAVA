package spring.beans;

public class Opratore {
 
     private String opID;
     private String oppass;

    public Opratore() {
    }

    public Opratore(String opID, String oppass) {
        this.opID = opID;
        this.oppass = oppass;
    }

    public String getOppass() {
        return oppass;
    }

    public void setOppass(String oppass) {
        this.oppass = oppass;
    }

    public String getOpID() {
        return opID;
    }

    public void setOpID(String opID) {
        this.opID = opID;
    }
     
}
