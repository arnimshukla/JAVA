
package spring.beans;

public class Signup {
private String name;
private String password;
private String enrolmant;
private String contact;
private String mailId;
private String course;
private String YOA;
private String address;
private String city;
private String state;
private String gender;
private String DOB;
private String tenthResult;
private String twResult;
private String graduation;
private String internship;
private String resume;
private String category;
private String UGCgpa;
private String cgpa;

    /**
     * @return the name
     */
     
     
    public Signup() {
    }

    @Override
    public String toString() {
        return  (name+""+password+""+enrolmant+""+contact+""+mailId+""+course+""+YOA+""+address+""+city+""+state+""+gender+""+DOB+""+tenthResult+""+twResult+""+graduation+""+internship+""+resume+""+category+""+UGCgpa+""+cgpa);
    }

    public Signup(String name, String password, String enrolmant, String contact, String mailId, String course, String YOA, String address, String city, String state, String gender, String DOB, String tenthResult, String twResult, String graduation, String internship, String resume, String category, String UGCgpa, String cgpa) {
        this.name = name;
        this.password = password;
        this.enrolmant = enrolmant;
        this.contact = contact;
        this.mailId = mailId;
        this.course = course;
        this.YOA = YOA;
        this.address = address;
        this.city = city;
        this.state = state;
        this.gender = gender;
        this.DOB = DOB;
        this.tenthResult = tenthResult;
        this.twResult = twResult;
        this.graduation = graduation;
        this.internship = internship;
        this.resume = resume;
        this.category = category;
        this.UGCgpa = UGCgpa;
        this.cgpa = cgpa;
    }

    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the enrolmant
     */
    public String getEnrolmant() {
        return enrolmant;
    }

    /**
     * @param enrolmant the enrolmant to set
     */
    public void setEnrolmant(String enrolmant) {
        this.enrolmant = enrolmant;
    }

    /**
     * @return the contact
     */
    public String getContact() {
        return contact;
    }

    /**
     * @param contact the contact to set
     */
    public void setContact(String contact) {
        this.contact = contact;
    }

    /**
     * @return the mailId
     */
    public String getMailId() {
        return mailId;
    }

    /**
     * @param mailId the mailId to set
     */
    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    /**
     * @return the course
     */
    public String getCourse() {
        return course;
    }

    /**
     * @param course the course to set
     */
    public void setCourse(String course) {
        this.course = course;
    }

    /**
     * @return the YOA
     */
    public String getYOA() {
        return YOA;
    }

    /**
     * @param YOA the YOA to set
     */
    public void setYOA(String YOA) {
        this.YOA = YOA;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * @param city the city to set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * @return the state
     */
    public String getState() {
        return state;
    }

    /**
     * @param state the state to set
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * @param gender the gender to set
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * @return the DOB
     */
    public String getDOB() {
        return DOB;
    }

    /**
     * @param DOB the DOB to set
     */
    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    /**
     * @return the tenthResult
     */
    public String getTenthResult() {
        return tenthResult;
    }

    /**
     * @param tenthResult the tenthResult to set
     */
    public void setTenthResult(String tenthResult) {
        this.tenthResult = tenthResult;
    }

    /**
     * @return the twResult
     */
    public String getTwResult() {
        return twResult;
    }

    /**
     * @param twResult the twResult to set
     */
    public void setTwResult(String twResult) {
        this.twResult = twResult;
    }

    /**
     * @return the graduation
     */
    public String getGraduation() {
        return graduation;
    }

    /**
     * @param graduation the graduation to set
     */
    public void setGraduation(String graduation) {
        this.graduation = graduation;
    }

    /**
     * @return the internship
     */
    public String getInternship() {
        return internship;
    }

    /**
     * @param internship the internship to set
     */
    public void setInternship(String internship) {
        this.internship = internship;
    }

    /**
     * @return the resume
     */
    public String getResume() {
        return resume;
    }

    /**
     * @param resume the resume to set
     */
    public void setResume(String resume) {
        this.resume = resume;
    }

    /**
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * @return the UGCgpa
     */
    public String getUGCgpa() {
        return UGCgpa;
    }

    /**
     * @param UGCgpa the UGCgpa to set
     */
    public void setUGCgpa(String UGCgpa) {
        this.UGCgpa = UGCgpa;
    }

    /**
     * @return the cgpa
     */
    public String getCgpa() {
        return cgpa;
    }

    /**
     * @param cgpa the cgpa to set
     */
    public void setCgpa(String cgpa) {
        this.cgpa = cgpa;
    }

}
