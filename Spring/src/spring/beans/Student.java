package spring.beans;
public class Student {

private String studentID;
private String studentPassword;
private String NewPassword;
private String ConformNewPassword;


    public Student() {
    }

    public Student(String studentID, String studentPassword) {
        this.studentID = studentID;
        this.studentPassword = studentPassword;
    }

    public String getStudentPassword() {
        return studentPassword;
    }

    public void setStudentPassword(String studentPassword) {
        this.studentPassword = studentPassword;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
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
