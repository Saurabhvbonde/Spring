package DBOperation;

import java.util.List;

import Person.Person;

public interface DBOperationInterface {
	
	public int addPerson(Person p);
	public int updatePerson(Person p);
	public int deletePerson(int id);
	public List<Person>displayList();
	
	
	
	

}
