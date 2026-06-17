package DBOperation;


import java.util.Set;

import POJOClassAuthor.Author;

public interface AuthorBookInterface {
	public void addBook(Author a);
	public int updateBook(Author a);
	public int deleteBook(int id);
	public Set<Author> displayList();
}
