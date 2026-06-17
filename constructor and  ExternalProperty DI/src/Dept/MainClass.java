package Dept;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext cp = new ClassPathXmlApplicationContext("applicationContext.xml");
		DeptDetails dd=cp.getBean("E",DeptDetails.class);
		dd.getDetails();
	}

}
