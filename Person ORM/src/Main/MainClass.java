package Main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import POJOClass.Person;
import Services.PersonServices;

public class MainClass {

	public static void main(String[] args) throws NumberFormatException, IOException  {
	ClassPathXmlApplicationContext cp=new ClassPathXmlApplicationContext("applicationContext.xml");
	PersonServices es=cp.getBean("per",PersonServices.class);
	BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
	
	List<Person> p=null;
	int isRepeat;
	do {
		System.out.println("which operation do you want");
		System.out.println("Press 1. for Add Person");
		System.out.println("Press 2. for View All Person");
		System.out.println("Press 3. for Update Person");
		System.out.println("Press 4. For Delete Person");
		System.out.println("Press 5. Search By City");
		
		int option=Integer.parseInt(br.readLine());
		
switch(option){
case 1:System.out.println("Enter Pid");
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
		es.createPerson(new Person(pid,name,city,adhar,income,email));
break;

case 2:
	p=es.viewAll();
	for(Person obj:p) {
	System.out.println("Pid :"+obj.getP_id());
	System.out.println("Name :"+obj.getName());
	System.out.println("Email :"+obj.getEmail());
	System.out.println("City :"+obj.getCity());
	es.viewAll();
}
break;

case 3:System.out.println("Enter id");
int id=Integer.parseInt(br.readLine());
p=es.viewAll();
for(Person pe:p) {
	if (pe.getP_id()==id) {
		System.out.println("Enter email");
		String e=br.readLine();
		System.out.println("Enter city");
		String c=br.readLine();
		Person per=new Person();
		per.setP_id(id);
		per.setEmail(e);
		per.setCity(c);
		es.updatePerson(per);
	}
	else {
		System.out.println("Invalid id");
	}
}
break;
case 4:int m=0;
es.deletePerson(m);
break;
case 5:System.out.println("Enter the City");
String cname=br.readLine();
p=es.viewAll();
for(Person pe:p) {
	if(pe.getCity().equals(cname)) {
	System.out.println("Pid :"+pe.getP_id());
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
	
	
	


