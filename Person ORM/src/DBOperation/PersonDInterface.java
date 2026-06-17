package DBOperation;

import java.util.List;

import POJOClass.Person;

public interface PersonDInterface {
	public void addPerson(Person p);
	public int updatePerson(Person p);
	public int deletePerson(int id);
	public List<Person> displayList();
	

}
