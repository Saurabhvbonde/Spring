package POJOClassAuthor;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import POJOClassBook.Book;

@Entity
@Table(name="author")
public class Author {
	@Id
	@Column(name="author_id")
	private int author_id ;
	@Column(name="name")
	private String name ;
	@Column(name="email")
	private String email ;
	@Column(name="contact")
	private String contact ;
	
	public int getAuthor_id() {
		return author_id;
	}
	public void setAuthor_id(int author_id) {
		this.author_id = author_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="author_id")
	private Set<Book>bk;

	public Set<Book> getBk() {
		return bk;
	}
	public void setBk(Set<Book> bk) {
		this.bk = bk;
	}
	
	public Author(int author_id, String name, String email, String contact, Set<Book> bk) {
		super();
		this.author_id = author_id;
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.bk = bk;
	}
	
	public Author() {	
		
	}
	@Override
	public String toString() {
		return "Author [author_id=" + author_id + ", name=" + name + ", email=" + email + ", contact=" + contact
				+ ", bk=" + bk + "]";
	}
	
	
}
