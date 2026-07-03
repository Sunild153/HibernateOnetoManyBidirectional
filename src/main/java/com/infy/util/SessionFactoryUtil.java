package com.infy.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.infy.Customer;
import com.infy.Order;

public class SessionFactoryUtil {
	
	public static SessionFactory getSessionFactory() {
 	Configuration configuration = new Configuration();
	configuration.configure("hibernate.cfg.xml");
	configuration.addAnnotatedClass(Customer.class);
	configuration.addAnnotatedClass(Order.class);
	return configuration.buildSessionFactory();
	}
	
}
