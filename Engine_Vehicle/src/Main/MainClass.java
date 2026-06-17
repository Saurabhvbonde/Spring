package Main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import Vehicle.VehicleImpl;
import Vehicle.VehicleIner;

public class MainClass {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext cp = new ClassPathXmlApplicationContext("applicationContext.xml");
		VehicleIner v=cp.getBean("V",Vehicle.VehicleIner.class);
		v.showDetails();

	}

}
