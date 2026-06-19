package com.emp.Employee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class App {

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.setEmployeeId(110);
        e1.setEmployeeName("rishika");
        e1.setDepartment("CSE");
        e1.setSalary(55000);
        e1.setJoiningDate("2023-06-05");
       

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(Employee.class);

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        
      //   session.persist(e1);
           
           session.beginTransaction();
         session.merge(e1);
           
        System.out.println(e1);
//         Employee e2=session.find(Employee.class,103);
//         if(e2!=null) {
//         session.remove(e2);
//       }
           session.getTransaction().commit();
          
           session.close();
           factory.close();
    }
}