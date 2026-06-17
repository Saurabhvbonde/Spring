package PersonOperation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import DBOperation.DBOperationImpl;
import Person.Person;

public class PersonOperationImpl implements PersonOperationInterface {
	BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
	DBOperationImpl db;
	
	public PersonOperationImpl(DBOperationImpl db) {
		super();
		this.db = db;
	}
	public PersonOperationImpl() {
		
	}
	public DBOperationImpl getDb() {
		return db;
	}
	public void setDb(DBOperationImpl db) {
		this.db = db;
	}

	@Override
	public void addPerson(Person p) {
		if(db.addPerson(p)>0)
			System.out.println("Person Added");
		else
			System.out.println("Some Error");

	}

	@Override
	public void updatePerson(Person p) {
		if(db.updatePerson(p)>0)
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
		if(db.deletePerson(pid)>0)
			System.out.println("Person Deleted");
		else
			System.out.println("Some Error");

	}

	@Override
	public List<Person> viewAll() {
		List<Person> pe=db.displayList();
		return pe;

	}

}
