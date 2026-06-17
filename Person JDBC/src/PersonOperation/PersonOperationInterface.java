package PersonOperation;

import java.util.List;

import Person.Person;

public interface PersonOperationInterface {
	void addPerson(Person p);
	void updatePerson(Person p);
	void deletePerson(int id);
	List<Person> viewAll();
	

}
