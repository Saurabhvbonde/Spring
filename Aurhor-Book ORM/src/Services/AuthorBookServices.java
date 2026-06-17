package Services;

import java.util.List;
import java.util.Set;

import POJOClassAuthor.Author;


public interface AuthorBookServices {
	public void createBook(Author a);
	Set<Author > viewAll();
	void updateBook(Author a);
	void deleteBook(int id);

}
