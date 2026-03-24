package spring.beans;
public class Registration {
 private String Name;
 private String Dob;
 private String Contact;
 private String tenth;
 private String twelth;
 private String CGPA;
 private String lang;
 private String yop;
 private String Stream;
 private String Certification;

    public Registration() {
    }

    public Registration(String Name, String Dob, String Contact, String tenth, String twelth, String CGPA, String lang, String yop, String Stream, String Certification) {
        this.Name = Name;
        this.Dob = Dob;
        this.Contact = Contact;
        this.tenth = tenth;
        this.twelth = twelth;
        this.CGPA = CGPA;
        this.lang = lang;
        this.yop = yop;
        this.Stream = Stream;
        this.Certification = Certification;
    }

    public String getCertification() {
        return Certification;
    }

    public void setCertification(String Certification) {
        this.Certification = Certification;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getDob() {
        return Dob;
    }

    public void setDob(String Dob) {
        this.Dob = Dob;
    }

    public String getContact() {
        return Contact;
    }

    public void setContact(String Contact) {
        this.Contact = Contact;
    }

    public String getTenth() {
        return tenth;
    }

    public void setTenth(String tenth) {
        this.tenth = tenth;
    }

    public String getTwelth() {
        return twelth;
    }

    public void setTwelth(String twelth) {
        this.twelth = twelth;
    }

    public String getCGPA() {
        return CGPA;
    }

    public void setCGPA(String CGPA) {
        this.CGPA = CGPA;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public String getYop() {
        return yop;
    }

    public void setYop(String yop) {
        this.yop = yop;
    }

    public String getStream() {
        return Stream;
    }

    public void setStream(String Stream) {
        this.Stream = Stream;
    }
 
 
}
