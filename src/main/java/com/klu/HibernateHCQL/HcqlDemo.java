package com.klu.HibernateHCQL;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import com.klu.HibernateHCQL.model.Student;

@SuppressWarnings("deprecation")
public class HcqlDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Student 1
        Student stu1 = new Student();
        stu1.setSrollno(1);
        stu1.setSname("srikrishna");
        stu1.setSemfee(40000.0);
        session.persist(stu1);

        // Student 2
        Student stu2 = new Student();
        stu2.setSrollno(2);
        stu2.setSname("krishna");
        stu2.setSemfee(20000.0);
        session.persist(stu2);

        // HCQL (Criteria)
        Criteria c = session.createCriteria(Student.class);
        c.add(Restrictions.gt("semfee", 30000.0)); // ✅ FIX HERE

        List<Student> list = c.list();

        System.out.println("Students with fee > 30000:");
        for (Student s : list) {
            System.out.println(
                    s.getSrollno() + " " +
                    s.getSname() + " " +
                    s.getSemfee()
            );
        }

        tx.commit();
        session.close();
        sf.close();
    }
}