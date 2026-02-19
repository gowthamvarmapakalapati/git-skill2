package com.myspringapp.HibernateHQLSkillThree.util;

public class HibernateUtil {
	public static void main(String[] args) {
	    SessionFactory factory = HibernateUtil.getSessionFactory();
	    Session session = factory.openSession();
	    
	    ProductDataLoader.loadSampleProducts(session);
	    
	    session.close();
	    factory.close();
	}

}
