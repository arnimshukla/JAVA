package spring.beans;

public class Company {
    
private String cmpName;    
private String date;    
private String packages;    
private String stream;    
private String language;    
private String yearOfPassout;    
private String tenth;    
private String twelth;    
private String CGPA;    

    public Company() {
    }

    public Company(String cmpName, String date, String packages, String stream, String language, String yearOfPassout, String tenth, String twelth, String CGPA) {
        this.cmpName = cmpName;
        this.date = date;
        this.packages = packages;
        this.stream = stream;
        this.language = language;
        this.yearOfPassout = yearOfPassout;
        this.tenth = tenth;
        this.twelth = twelth;
        this.CGPA = CGPA;
    }

    public String getCGPA() {
        return CGPA;
    }

    public void setCGPA(String CGPA) {
        this.CGPA = CGPA;
    }

    public String getCmpName() {
        return cmpName;
    }

    public void setCmpName(String cmpName) {
        this.cmpName = cmpName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPackages() {
        return packages;
    }

    public void setPackages(String packages) {
        this.packages = packages;
    }

    public String getStream() {
        return stream;
    }

    public void setStream(String stream) {
        this.stream = stream;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getYearOfPassout() {
        return yearOfPassout;
    }

    public void setYearOfPassout(String yearOfPassout) {
        this.yearOfPassout = yearOfPassout;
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


}   