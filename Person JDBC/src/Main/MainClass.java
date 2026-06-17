package Main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import Person.Person;
import PersonOperation.PersonOperationInterface;
public class MainClass {

	public static void main(String[] args) throws  IOException {
		ClassPathXmlApplicationContext cp=new ClassPathXmlApplicationContext("applicationContext.xml");
		PersonOperationInterface poi=cp.getBean("pi",PersonOperationInterface.class);
		BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
		int isRepeat;
		List<Person>p=poi.viewAll();
		
		do {
			System.out.println("which operation do you want");
			System.out.println("Press 1. for Add Person");
			System.out.println("Press 2. for View All Person");
			System.out.println("Press 3. for Update Person");
			System.out.println("Press 4. For Delete Person");
			System.out.println("Press 5. Search By City");
			
			int option=Integer.parseInt(br.readLine());
			
	switch(option){
	case 1://poi.addPerson(new Person(2,"saurabh","Bhusawal","898767543478",2000,"sau@gmail.com"));
			System.out.println("Enter Pid");
			int pid=Integer.parseInt(br.readLine());
			System.out.println("Enter Name");
			String name=br.readLine();
			System.out.println("Enter city");
			String city=br.readLine();
			System.out.println("Enter Aadhar No");
			String adhar=br.readLine();
			System.out.println("Enter income");
			int income=Integer.parseInt(br.readLine());
			System.out.println("Enter Email");
			String email=br.readLine();
			poi.addPerson(new Person(pid,name,city,adhar,income,email));
	break;
	
	case 2:for(Person obj:p) {
		System.out.println("Pid :"+obj.getPid());
		System.out.println("Name :"+obj.getName());
		System.out.println("Email :"+obj.getEmail());
		System.out.println("City :"+obj.getCity());
		poi.viewAll();
	}
	break;
	
	case 3:System.out.println("Enter id");
	int id=Integer.parseInt(br.readLine());
	for(Person pe:p) {
		if (pe.getPid()==id) {
			System.out.println("Enter email");
			String e=br.readLine();
			System.out.println("Enter city");
			String c=br.readLine();
			Person per=new Person();
			per.setPid(id);
			per.setEmail(e);
			per.setCity(c);
			poi.updatePerson(per);
		}
		else {
			System.out.println("Invalid id");
		}
	}
	break;
	case 4:int m=0;
	poi.deletePerson(m);
	break;
	case 5:System.out.println("Enter the City");
	String cname=br.readLine();
	for(Person pe:p) {
		if(pe.getCity().equals(cname)) {
		System.out.println("Pid :"+pe.getPid());
		System.out.println("Name :"+pe.getName());
		System.out.println("Email :"+pe.getEmail());
		
		}
		else {
			System.out.println("City is not Exit");
		}
	}
	}
	System.out.println("IF you want to perform Again press 1\n if want exit press 0");
	isRepeat=Integer.parseInt(br.readLine());
}while(isRepeat==1);
}
	
}
		
		
		
		
		
		
		
		//poi.addPerson(new Person(1,"yash","pune","898767543478",2000,"yash@gmail.com"));
		//poi.viewAll();
		//int pid=0;
		//poi.deletePerson(pid);
		/*System.out.println("Enter pid");
		int pid=Integer.parseInt(br.readLine());
		for(Person pe:p) {
			if (pe.getPid()==pid) {
				System.out.println("Enter email");
				String email=br.readLine();
				System.out.println("Enter city");
				String city=br.readLine();
				Person per=new Person();
				per.setPid(pid);
				per.setEmail(email);
				per.setCity(city);
				poi.updatePerson(per);
			}
			else {
				System.out.println("Invalid id");
			}
		}
		
	}*/


