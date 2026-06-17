package POJOClassBook;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="book")
public class Book {
	@Id
	@Column(name="book_id")
	private int book_id ;
	@Column(name="b_name")
	private String b_name;
	@Column(name="price")
	private int price ;
	
	public Book(int book_id, String b_name, int price) {
		super();
		this.book_id = book_id;
		this.b_name = b_name;
		this.price = price;
	}
	public Book() {
		
	}
	public int getBook_id() {
		return book_id;
	}
	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}
	public String getB_name() {
		return b_name;
	}
	public void setB_name(String b_name) {
		this.b_name = b_name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Book [book_id=" + book_id + ", b_name=" + b_name + ", price=" + price + "]";
	}
	

}
