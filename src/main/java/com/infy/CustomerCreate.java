package com.infy;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.infy.util.SessionFactoryUtil;

public class CustomerCreate {

	static Session session = null;
	public static void main(String args[]) {
		SessionFactory sessionFactory = SessionFactoryUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.getTransaction();
		transaction.begin();
		//Save order
		/*Customer customer = new Customer();
		customer.setCust_name("Joy");
		customer.setCust_addr("US");
		customer.setCust_phone("22222");
		Order order = new Order();
		order.setOrder_name("CYCLE");
		order.setPrice(5000);
		order.setCustomer(customer);
		session.save(order);*/
		//save customer
		/*Order order1 = new Order();
		order1.setOrder_name("truck");
		order1.setPrice(65000);
		Order order2 = new Order();
		order2.setOrder_name("van");
		order2.setPrice(12000);
		List<Order> order = new ArrayList();
		order.add(order1);
		order.add(order2);
		Customer customer = new Customer();
		customer.setCust_name("raj");
		customer.setCust_addr("Uk");
		customer.setCust_phone("555555");
		order1.setCustomer(customer);
		order2.setCustomer(customer);
		customer.setOrders(order);		
		session.save(customer);*/
		
		//dirty checking
		
		// Customer customer = session.get(Customer.class,4); session.delete(customer);
		 
		/*System.out.println(customer.getCust_name());
		//customer.setCust_name("Gnapika");
		List<Order> orders = customer.getOrders();
		for (Order order : orders) {
			System.out.println("order:"+ order.getOrder_name() +"-"+order.getPrice());
			
		}*/
		//delete order but not customer
	
		 Order order = session.get(Order.class, 9); 
		 //there are couple of orders for a customer if we delete one order we will get  
		 
		 session.delete(order);
		 
		
		transaction.commit();
	
	}

}
