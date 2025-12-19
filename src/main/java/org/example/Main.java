package org.example;

import org.example.customException.BookNotAvailableException;
import org.example.customException.IdDoesNotFoundException;
import org.example.dao.BookDao;
import org.example.dao.PersonBookDetailDao;
import org.example.dao.PersonDao;
import org.example.dao.impl.BookDaoImpl;
import org.example.dao.impl.PersonBookDetailDaoImpl;
import org.example.dao.impl.PersonDaoImpl;
import org.example.mapper.BookMapper;
import org.example.mapper.PersonMapper;
import org.example.model.Book;
import org.example.model.BookStatus;
import org.example.model.Person;
import org.example.service.BookService;
import org.example.service.LibraryService;
import org.example.service.PersonService;
import org.example.service.impl.BookServiceImpl;
import org.example.service.impl.LibraryServiceImpl;
import org.example.service.impl.PersonServiceImpl;
import org.example.util.DbConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Logger logger = LoggerFactory.getLogger(Main.class);
        Scanner sc = new Scanner(System.in);

        try (Connection connection = DbConnection.getConnection()) {

            // dao
            PersonDao personDao = new PersonDaoImpl(connection,new PersonMapper());
            BookDao bookDao = new BookDaoImpl(connection, new BookMapper());
            PersonBookDetailDao personBookDetailDao = new PersonBookDetailDaoImpl(connection);

            // service
            PersonService personService = new PersonServiceImpl(personDao);
            BookService bookService = new BookServiceImpl(bookDao);
            LibraryService libraryService = new LibraryServiceImpl(bookDao, personDao, personBookDetailDao);

            //login
            System.out.print("Enter your Person ID: ");
            int loginId = sc.nextInt();
            sc.nextLine();

            Optional<Person> loggedInOpt = personService.getById(loginId);
            Person loggedIn = loggedInOpt.get();

            String currentRole = loggedIn.getRole();

            System.out.println("Logged in as: " + loggedIn.getName() + " | Role: " + currentRole);

            while (true) {

                System.out.println("\n********** MENU **********");

                if (currentRole.equalsIgnoreCase("ADMIN")) {
                    System.out.println("1. Add Person");
                    System.out.println("2. View All Persons");
                    System.out.println("3. Add Book");
                    System.out.println("4. View Books by Person");
                    System.out.println("5. View All Books");
                    System.out.println("6. Issue Book");
                    System.out.println("7. Return Book");
                    System.out.println("8. Search Book by title");
                    System.out.println("9. Exit");
                } else {
                    System.out.println("5. View All Books");
                    System.out.println("6. Issue Book");
                    System.out.println("7. Return Book");
                    System.out.println("9. Exit");
                }

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {

                        case 1 -> {
                            if (!currentRole.equalsIgnoreCase("ADMIN")) {
                                System.out.println("ACCESS DENIED");
                                break;
                            }
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Role (ADMIN/USER): ");
                            String role = sc.nextLine().toUpperCase();

                            personService.addPerson(new Person(name, role));
                            System.out.println("Person Added Successfully!");
                        }

                        case 2 -> {
                            if (!currentRole.equalsIgnoreCase("ADMIN")) {
                                System.out.println("ACCESS DENIED");
                                break;
                            }
                            personService.getAllPersons()
                                    .forEach(System.out::println);
                        }

                        case 3 -> {
                            if (!currentRole.equalsIgnoreCase("ADMIN")) {
                                System.out.println("ACCESS DENIED");
                                break;
                            }
                            System.out.print("Enter Title: ");
                            String title = sc.nextLine();
                            System.out.print("Enter Author: ");
                            String author = sc.nextLine();
                            System.out.print("Enter Publish Year: ");
                            int publishyear = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Status (AVAILABLE/BORROWED/COMING_SOON): ");
                            BookStatus book_status =BookStatus.valueOf(sc.next().toUpperCase());

                            bookService.addBook(new Book(title, author, publishyear, book_status)
                            );
                            System.out.println("Book Added Successfully!");
                        }

                        case 5 -> bookService.getAllBooks()
                                .forEach(System.out::println);

                        case 6 -> {
                            System.out.print("Enter Person ID: ");
                            int personId = sc.nextInt();
                            System.out.print("Enter Book ISBN: ");
                            int bookId = sc.nextInt();

                            libraryService.borrowBook(personId, bookId);
                            System.out.println("Book Issued Successfully!");
                        }

                        case 7 -> {
                            System.out.print("Enter Person ID: ");
                            int personId = sc.nextInt();
                            System.out.print("Enter Book ISBN: ");
                            int bookId = sc.nextInt();

                            libraryService.returnBook(personId, bookId);
                            System.out.println("Book Returned Successfully!");
                        }

                        case 8 -> {
                            System.out.print("Enter Book Title: ");
                            String searchTitle = sc.nextLine();
                            List<Book> books =
                                    bookService.findByTitle(searchTitle);
                            books.forEach(System.out::println);
                        }

                        case 9 -> {
                            System.out.println("Exiting...");
                            return;
                        }

                        default -> System.out.println("Invalid Option!");
                    }

                } catch (Exception e) {
                    logger.error("ERROR: {}", e.getMessage());
                }
            }

        } catch (SQLException | IdDoesNotFoundException | BookNotAvailableException e) {
            logger.error("Startup Error: {}", e.getMessage());
        }
    }
}
