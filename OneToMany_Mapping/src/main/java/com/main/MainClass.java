package com.main;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Department;
import com.entity.Employee;

public class MainClass {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		cfg.addAnnotatedClass(Department.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Department dept = new Department();
		dept.setDeptName("Account");

		Employee e1 = new Employee();
		e1.setEmpName("neha");
		e1.setSalary(45000);
		e1.setDepartment(dept);

		Employee e2 = new Employee();
		e2.setEmpName("zoya");
		e2.setSalary(55000);
		e2.setDepartment(dept);

		Employee e3 = new Employee();
		e3.setEmpName("sayra");
		e3.setSalary(35000);
		e3.setDepartment(dept);

		dept.setEmployees(Arrays.asList(e1, e2, e3));

		ss.persist(dept);
		System.out.println("Data is inserted...");
		tr.commit();
		ss.close();

	}

}
