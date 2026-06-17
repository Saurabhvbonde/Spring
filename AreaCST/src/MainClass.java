import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext cp = new ClassPathXmlApplicationContext("applicationContext.xml");
		 Shape c=cp.getBean("C1",Shape.class);
		 c.getData();
		 c.calculateArea();
		 Shape t=cp.getBean("T1",Shape.class);
		 t.getData();
		 t.calculateArea();
		 Shape s=cp.getBean("S1",Shape.class);
		 s.getData();
		 s.calculateArea();
	}

}
