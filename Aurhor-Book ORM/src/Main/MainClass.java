package Main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import POJOClassAuthor.Author;
import POJOClassBook.Book;
import Services.AuthorBookServices;

public class MainClass {

	public static void main(String[] args) throws NumberFormatException, IOException {
		ClassPathXmlApplicationContext cp=new ClassPathXmlApplicationContext("applicationContext.xml");
		AuthorBookServices as=cp.getBean("abs",AuthorBookServices.class);
		BufferedReader br=new BufferedReader (new InputStreamReader(System.in));
		Book bk=new Book(2,"java",300);
		Set<Book>b=new HashSet<Book>();
		Set<Author>a=new HashSet<Author>();
		//as.viewAll();
		//b.add(bk);
		//as.createBook(new Author(2,"shri","shri@gmail.com","7709798256",b));
		//as.viewAll()
		//int id=0;
		//as.deleteBook(id);
		
		/*System.out.println("Enter id");
		int id=Integer.parseInt(br.readLine());
		for(Author pe:a) {
			if (pe.getAuthor_id()==id) {
				System.out.println("Enter email");
				String email=br.readLine();
				System.out.println("Enter contact");
				String contact=br.readLine();
				Author per=new Author();
				per.setAuthor_id(id);
				per.setEmail(email);
				per.setContact(contact);
				as.updateBook(per);
			}
			else {
				System.out.println("Invalid id");
			}
		}*/
	}

}
