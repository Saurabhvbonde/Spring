package Services;

import java.util.List;

import POJOClass.Person;

public interface PersonServices {
	public void createPerson(Person p);
	List<Person> viewAll();
	void updatePerson(Person p);
	void deletePerson(int id);

}
