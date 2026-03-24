    package spring.dao;

import java.sql.SQLException;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.HibernateTemplate;
import spring.beans.Admin;
import spring.beans.Company;
import spring.beans.Opratore;
import spring.beans.Registration;
import spring.beans.Student;

public class LogicalCode
{
    private HibernateTemplate template;

    /**
     * @return the template
     */
    public HibernateTemplate getTemplate() {
        return template;
    }

    /**
     * @param template the template to set
     */
    public void setTemplate(HibernateTemplate template) {
        this.template = template;
    }
    public boolean checkLogin(String AdminID, String Password)
    {
    List<Admin>list=template.find("from Admin where ID=? and Password=?",AdminID,Password);
    if(list.isEmpty())
        return false;
    else 
        return true;
    }
    public void updateAdminPassword(String AdminID,String NewPassword)
    {
    template.execute(new HibernateCallback<Object>()
    {
        @Override
        public Object doInHibernate(Session session) throws HibernateException, SQLException 
        {
            Admin record=(Admin)session.get(Admin.class,AdminID);
            if(record==null)
            {
                return false;
            }
            else
            {
               record.setPassword(NewPassword);
               session.update(record);
               
            }
                   return true;
            }
        
    });                                
    }
    public void genrateStudentID(Student std)
    {
     template.save(std);
    }
    public void insertCompany(Company company)
    {
     template.save(company);
    }
    public void genrateOpratorID(Opratore opratore)
    {
        template.save(opratore);
    }
    public void insertRegistration(Registration registration)
    {
       template.save(registration);
    }
     public boolean checkStudentLogin(String studentID, String studentPassword)
    {
    List<Student>list=template.find("from Student where ID=? and Password=?",studentID,studentPassword);
    if(list.isEmpty())
        return false;
    else 
        return true;
    }
     public boolean checkOpratoreLogin(String opID, String oppass)
    {
    List<Opratore>list=template.find("from Opratore where ID=? and Password=?",opID,oppass);
    if(list.isEmpty())
        return false;
    else 
        return true;
    }
     public List loadStudentRecord()
        {
          List<Student> data=template.find("from Student");
          return data;
        }
     public void deleteStudentID(String studentID)
    {
        List<Student>data=template.find("from Student where studentID=?",studentID);
        for(Student data1:data)
            {
                template.delete(data1);
    }
    }
       public List loadCompany()
        {
          List<Company> data=template.find("from Company");
          return data;
        }
     public void deleteCompany(String cmpName)
    {
        List<Company>data=template.find("from Company where cmpName=?",cmpName);
        for(Company data2:data)
            {
                template.delete(data2);
    }
    }
       public void updateStudentPassword(String studentID,String NewPassword)
    {
    template.execute(new HibernateCallback<Object>()
    {
        @Override
        public Object doInHibernate(Session session) throws HibernateException, SQLException 
        {
            Student record=(Student)session.get(Student.class,studentID);
            if(record==null)
            {
                return false;
            }
            else
            {
               record.setStudentPassword(NewPassword);
               session.update(record);
               
            }
                   return true;
            }
        
    });                                
    }
       public List searchCompany(String cmpName)
        {
          List<Company> data=template.find("from Company where cmpName=?",cmpName);
          return data;
        }
       public void updateCompany(String oldCmpName,String cmpName,String date,String packages,String stream,String language,String yearOfPassout,String tenth,String twelth,String CGPA)
       {
        List<Company> data=template.find("from Company where cmpName=?",oldCmpName);
        
        for(Company data1:data)
        {
            data1.setCmpName(cmpName);
            data1.setPackages(packages);
            data1.setDate(date);
            data1.setLanguage(language);
            data1.setStream(stream);
            data1.setYearOfPassout(yearOfPassout);
            data1.setTenth(tenth);
            data1.setTwelth(twelth);
            data1.setTwelth(twelth);
            data1.setCGPA(CGPA);
            
            template.update(data1);
            
        }
       
}  
}
    

