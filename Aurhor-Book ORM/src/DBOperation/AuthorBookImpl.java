package DBOperation;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Query;

import org.hibernate.Session;
import org.hibernate.SessionFactory;


import POJOClassAuthor.Author;

public class AuthorBookImpl implements AuthorBookInterface {
	private SessionFactory sf;
	
	public SessionFactory getSf() {
		return sf;
	}
	public void setSf(SessionFactory sf) {
		this.sf = sf;
	}
	

	@Override
	public void addBook(Author a) {
		Session s=sf.openSession();
		s.beginTransaction();		
		int i=(int)s.save(a);
		
		if(i>0) {
			System.out.println("Book added Successfully");
		}
		else {
			System.out.println("Some Error for Add");
		}
		s.getTransaction().commit();

	}

	@Override
	public int updateBook(Author a) {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery("update Author set contact='"+a.getContact()+"' where author_id="+a.getAuthor_id());
		int d=qry.executeUpdate();
		s.getTransaction().commit();
		return d;

	}

	@Override
	public int deleteBook(int id) {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery(" delete from Author where author_id="+id);
		int d=qry.executeUpdate();
		s.getTransaction().commit();
		return d;

	}

	@Override
	public Set<Author> displayList() {
		Session s=sf.openSession();
		s.beginTransaction();
		Query qry=s.createQuery("from Author");
		List<Author> clist= qry.getResultList();
		s.getTransaction().commit();
		Set<Author> au=new HashSet<Author>(clist);
		return au;
	}

}
