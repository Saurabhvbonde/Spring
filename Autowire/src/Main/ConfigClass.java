package Main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import Camera.CameraImpl;
import Mobile.MobileImpl;
import Processor.ProcessorImpl;

@Configuration
public class ConfigClass {
	@Bean
	public CameraImpl getCameraObj() {
		//return new CameraImpl("20pxl","64pxl");
		CameraImpl c=new CameraImpl();
		c.setFCamera("24pxl");
		c.setRCamera("64pxl");
		return c;
	}
	@Bean
	public ProcessorImpl getProcessorObj() {
		
		//return new ProcessorImpl("Rizen","28mbps");
		ProcessorImpl p=new ProcessorImpl();
		p.setPType("microsoft");
		p.setPSpeed("128km");
		return p;	
	}
	@Bean(name="M")
	public MobileImpl getMobileObj() {
		MobileImpl m=new MobileImpl();
		m.setmName("Oppo");
		m.setC(getCameraObj());
		m.setP(getProcessorObj());
		return m;
	}
	
	

}
