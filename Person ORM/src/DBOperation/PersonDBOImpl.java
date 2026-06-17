package DBOperation;

import java.util.List;

import javax.persistence.Query;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import POJOClass.Person;

public class PersonDBOImpl implements PersonDInterface {
	private SessionFactory sf;	
	
	public SessionFactory getSf() {
		return sf;
	}
	public void setSf(SessionFactory sf) {
		this.sf = sf;
	}
	
	@Override
	public void addPerson(Person p) {
		Session s=sf.openSession();
		s.beginTransaction();		
		int i=(int)s.save(p);
		
		if(i>0) {
			System.out.println("Person added Successfully");
		}
		else {
			System.out.println("Some Error for Add");
		}
		s.getTransaction().commit();

	}
	@Override
	public List<Person> displayList() {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery("from Person");
		List<Person> clist=qry.getResultList();
		s.getTransaction().commit();
		return clist;
		
	}
	@Override
	public int updatePerson(Person p) {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery("update Person set email='"+p.getEmail()+"',city='"+p.getCity()+"' where p_id="+p.getP_id());
		int d=qry.executeUpdate();
		s.getTransaction().commit();
		return d;
	}
	
	@Override
	public int deletePerson(int id) {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery(" delete from Person where p_id="+id);
		int d=qry.executeUpdate();
		s.getTransaction().commit();
		return d;
	}
	

}
