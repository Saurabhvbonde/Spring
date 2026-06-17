package Services;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Set;

import DBOperation.AuthorBookImpl;
import POJOClassAuthor.Author;
import POJOClassBook.Book;

public class AuthorBookServicesImpl implements AuthorBookServices {
	BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
	private AuthorBookImpl ab;
	
	public AuthorBookImpl getAb() {
		return ab;
	}

	public void setAb(AuthorBookImpl ab) {
		this.ab = ab;
	}

	@Override
	public void createBook(Author a) {
		ab.addBook(a);

	}

	@Override
	public Set<Author> viewAll() {
		Set<Author> pe=ab.displayList();
		for(Author obj:pe) {
			for(Book bk:obj.getBk()) {
				
			System.out.println("BOOK ID :"+bk.getBook_id());
			System.out.println("BOOK NAME :"+bk.getB_name());
			System.out.println("BOOK PRICE :"+bk.getPrice());
			System.out.println("Author Id :"+obj.getAuthor_id());
			System.out.println("Author Name :"+obj.getName());
			
			}
		}
		return pe;
	}

	@Override
	public void updateBook(Author a) {
		if(ab.updateBook(a)>0)
			System.out.println("Author Updated");
		else
			System.out.println("Some Error");


	}

	@Override
	public void deleteBook(int id) {
		System.out.println("Enter the bid");
		 try {
			id=Integer.parseInt(br.readLine());
		} catch (NumberFormatException e) {
			
			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
		if(ab.deleteBook(id)>0)
			System.out.println("Book Deleted");
		else
			System.out.println("Some Error");

	}

}


