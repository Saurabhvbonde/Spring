package Main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Mobile.MobileImpl;

public class MainClass {

	public static void main(String[] args) {
		
		//ClassPathXmlApplicationContext cp = new ClassPathXmlApplicationContext("applicationContext.xml");
		//MobileImpl m=cp.getBean("M",Mobile.MobileImpl.class);
		//m.getMobileDetails();
		AnnotationConfigApplicationContext ac= new AnnotationConfigApplicationContext(ConfigClass.class);
		MobileImpl m = ac.getBean("M",Mobile.MobileImpl.class);
		m.getMobileDetails();
	}

}
