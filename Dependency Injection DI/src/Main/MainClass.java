package Main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import Device.DeviceDetailsInterface;

public class MainClass {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext cp = new ClassPathXmlApplicationContext("applicationContext.xml");
		DeviceDetailsInterface d=cp.getBean("DD",DeviceDetailsInterface.class);
		d.getDeviceDetails();
		

	}

}
