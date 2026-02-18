package com.Harshit;

import com.Harshit.entity.Student;
import com.Harshit.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.ArrayList;
import java.util.List;


public class Model {

    public List<Student> read() {

        List<Student> students = new ArrayList<>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            students = session
                    .createNativeQuery("SELECT * FROM Student", Student.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }


    public void insert(String name, String email, int age, String gender) {
        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setAge(age);
        student.setGender(gender);

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(student);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }


    public void update(int id, String name, String email, int age, String gender) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Student student = session.get(Student.class, id);
            if (student != null) {
                student.setName(name);
                student.setEmail(email);
                student.setAge(age);
                student.setGender(gender);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }


    public void delete(int id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Student student = session.get(Student.class, id);
            if (student != null) {
                session.delete(student);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Student getUserById(int id) {
        Student student = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            student = session.get(Student.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return student;
    }

}
