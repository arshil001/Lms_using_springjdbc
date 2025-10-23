package com.substring.database;

import com.substring.database.dao.BookDao;
import com.substring.database.dao.IssueBookDao;
import com.substring.database.dao.UserDao;
import com.substring.database.entity.Book;
import com.substring.database.entity.IssueBook;
import com.substring.database.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@SpringBootApplication
public class SpringDatabaseProjectApplication implements CommandLineRunner {


	@Autowired
	private UserDao userDao;

	@Autowired
	private BookDao bookDao;

	@Autowired
	private IssueBookDao issueBookDao;

	public static void main(String[] args) {
		SpringApplication.run(SpringDatabaseProjectApplication.class, args);




	}

	@Override
	public void run(String... args) throws Exception {
//		User user = new User();
//		user.setId(new Random().nextInt(1000));
//		user.setName("Arsh");
//		user.setEmail("Aruduyftfgn@gmail.com");
//		user.setCity("Muzaffar Nagar");
//		user.setPassword("ArshTyagi@123");
//
//		userDao.saveUser(user);
	//	userDao.getSingleUser(615);

		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

		while(true)
		{

			try {


				System.out.println("Welcome to Library Management System");
				System.out.println("press 1 to Add Book");
				System.out.println("press 2 to view All Books");
				System.out.println("press 3 to search a Book");
				System.out.println("prpess 4 to update a Book");
				System.out.println("press 5 to delete a Book");
				System.out.println("press 6 to view a Book");
				System.out.println("press 7 to exit");

				System.out.println("press 8 to issue book to the user");
				System.out.println("press 9 to  return book from user");
				System.out.println("press 10 to view all issued book");


				System.out.println();

				System.out.println(" Enter the choice ");
				int choice = Integer.parseInt(bufferedReader.readLine());

				// Add book
				if (choice == 1) {

					System.out.println("Enter the book title: ");
					String title = bufferedReader.readLine();

					System.out.println("Enter the book about: ");
					String about = bufferedReader.readLine();
					System.out.println("Enter the book author: ");
					String author = bufferedReader.readLine();
					System.out.println("Enter the book language: ");
					String language = bufferedReader.readLine();
					System.out.println("Enter the book available:[T/F] ");
					String available = bufferedReader.readLine();

					boolean isAvailable = available.equalsIgnoreCase("T");
					System.out.println("Enter the book price");
					int price = Integer.parseInt(bufferedReader.readLine());


					Book book = new Book();

					book.setTitle(title);
					book.setAuthor(author);
					book.setAbout(about);
					book.setAvailable(isAvailable);
					book.setLanguage(language);
					book.setPriceOfDay(price);


					bookDao.save(book);
					System.out.println(" Book Added successfully");


				} else if (choice == 2) // to view All Books
				{
					System.out.println(" view All Books");
					System.out.println("---------------------------------------");

					List<Book> books = bookDao.getAll();
					System.out.println("Title | Author");
					books.forEach(book -> {
						System.out.println(book.getTitle() + "  : " + book.getAuthor());
					});
					System.out.println("--------------------------------");

				} else if (choice == 3) // to search a Book
				{
					System.out.println(" Enter title");
					String title = bufferedReader.readLine();

					List<Book> books=bookDao.search(title);
					System.out.println("ID | Author");
					books.forEach(book->
					{
						System.out.println(book.getId() + "|" + book.getAuthor());
					});

					System.out.println("----------------------------");

				} else if (choice == 4)// to update a book
				{

					System.out.println(" enter the book id");
					int bookId = Integer.parseInt(bufferedReader.readLine());

					System.out.println("Enter the book title: ");
					String title = bufferedReader.readLine();

					System.out.println("Enter the book about: ");
					String about = bufferedReader.readLine();

					System.out.println("Enter the book author: ");
					String author = bufferedReader.readLine();

					System.out.println("Enter the book language: ");
					String language = bufferedReader.readLine();

					System.out.println("Enter the book available:[T/F] ");
					String available = bufferedReader.readLine();
					boolean isAvailable = available.equalsIgnoreCase("T");
					System.out.println("Enter the book price");
					int price = Integer.parseInt(bufferedReader.readLine());

					Book newbook = new Book();
					newbook.setTitle(title);
					newbook.setAuthor(author);
					newbook.setAbout(about);
					newbook.setLanguage(language);
					newbook.setAvailable(isAvailable);
					newbook.setPriceOfDay(price);

					bookDao.update(bookId,newbook);

					System.out.println(" Book updated successfully ");

				} else if (choice == 5)// to delete a book
					{
						System.out.println(" Enter book Id");

						int bookId = Integer.parseInt(bufferedReader.readLine());

						bookDao.delete(bookId);
						System.out.println(" Book deleted successfully");

						System.out.println("---------------------------");

				}
				else if (choice == 6) {
					System.out.println("Enter the bookId");
					int bookId = Integer.parseInt(bufferedReader.readLine());

					Book book = bookDao.get(bookId);

					System.out.println(" Book Id : " + book.getId());
					System.out.println(" Book Title : " + book.getTitle());
					System.out.println(" Book Author : " + book.getAuthor());
					System.out.println(" Book About : " + book.getAbout());
					System.out.println(" Book Language : " + book.getLanguage());
					System.out.println(" Book Available : " + (book.isAvailable() ? "yes" : "No"));
					System.out.println("Book Price : "+ book.getPriceOfDay());

					System.out.println("----------------------------------");
				} else if (choice == 7) // to exit
				{
					System.out.println("Exiting the Application");
					break;
				}
				else if(choice==8)
				{
					System.out.println("Enter the bookId");
					int bookId = Integer.parseInt(bufferedReader.readLine());

					Book book = bookDao.get(bookId);
					if(!book.isAvailable())
					{
						System.out.println("book is not available for issue");
						return;
					}

					System.out.println("Enter the user id");
					int userId= Integer.parseInt(bufferedReader.readLine());
					User user=userDao.getUser(userId);


					LocalDate issueDate = LocalDate.now();

					System.out.println("Enter days to issue");
					int  days = Integer.parseInt(bufferedReader.readLine());

					int total_price = days* book.getPriceOfDay();

					LocalDate submitDate = issueDate.plusDays(days);

					// let's create  object of issuebook

					IssueBook issueBook = new IssueBook();
					issueBook.setBookId(book.getId());
					issueBook.setUserId(user.getId());
					issueBook.setIssueDate(issueDate);
					issueBook.setSubmitDate(submitDate);
					issueBook.setIssueForDay(days);
					issueBook.setTotalAmmount(total_price);
                    issueBook.setPenalty(0);
					issueBook.setReturned(false);

					issueBookDao.issueBook(issueBook);
					System.out.println("Book issued successfully");

					book.setAvailable(false);
					bookDao.update(book.getId(),book);


				}
				else {
					System.out.println(" Invalid Entry : Try again");
				}
			}catch (Exception e)
			{
				System.out.println(" Error occurred ");
			}

		}
	}
}
