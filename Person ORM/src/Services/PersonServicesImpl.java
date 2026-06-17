package Services;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import DBOperation.PersonDBOImpl;
import POJOClass.Person;

public class PersonServicesImpl implements PersonServices {
	private PersonDBOImpl pb;
	
	BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
	public PersonDBOImpl getPb() {
		return pb;
	}

	public void setPb(PersonDBOImpl pb) {
		this.pb = pb;
	}

	@Override
	public void createPerson(Person p) {
		pb.addPerson(p);

	}
	public List<Person> viewAll() {
		List<Person> pe=pb.displayList();
		for(Person obj:pe) {
			//System.out.println("Pid :"+obj.getP_id());
			//System.out.println("Name :"+obj.getName());
		}
		return pe;
	}
	
	public void updatePerson(Person p) {
		if(pb.updatePerson(p)>0)
			System.out.println("Person Updated");
		else
			System.out.println("Some Error");

	}
	
	@Override
	public void deletePerson(int pid) {
		
		System.out.println("Enter the Pid");
		 try {
			pid=Integer.parseInt(br.readLine());
		} catch (NumberFormatException e) {
			
			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
		if(pb.deletePerson(pid)>0)
			System.out.println("Person Deleted");
		else
			System.out.println("Some Error");

	}

}
