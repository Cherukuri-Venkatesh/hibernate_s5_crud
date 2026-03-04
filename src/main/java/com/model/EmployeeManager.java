package com.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.TypedQuery;

public class EmployeeManager 
{
 public String insertData(Employee e1)
 {
  SessionFactory sf=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
  Session se=sf.openSession();
  se.getTransaction().begin();
  se.persist(e1);//used persist to store
  se.getTransaction().commit();
  sf.close();
  se.close();
  return "Data inserted Successfully";
  
 }
 
 public List<Employee> getData() 
 {
	 List<Employee>list=new ArrayList<Employee>();
	 SessionFactory sf=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	 Session se=sf.openSession();
	 se.getTransaction().begin();
	 TypedQuery<Employee> qry =se.createQuery("select e from Employee e",Employee.class);
	 list=qry.getResultList();
	 se.getTransaction().commit();
	 sf.close();
	 se.close();
	 return list;
 }

}