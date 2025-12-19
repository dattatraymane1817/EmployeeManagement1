package org.example;

import org.example.customException.DatabaseConnectionException;
import org.example.customException.IdDoesNotFoundException;
import org.example.customException.InvalidCredentialException;
import org.example.model.Book;
import org.example.model.Person;
import org.example.model.BookStatus;
import org.example.service.BookService;
import org.example.service.LibraryService;
import org.example.service.PersonService;
import org.example.service.impl.BookServiceImpl;
import org.example.service.impl.LibraryServiceImpl;
import org.example.service.impl.PersonServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static void main(String[]args ) {

        Scanner sc = new Scanner(System.in);

        PersonService personService = new PersonServiceImpl();
        BookService bookService = new BookServiceImpl();
        LibraryService libraryService = new LibraryServiceImpl();

        while (true) {
            System.out.println("\n========== LIBRARY MANAGEMENT ==========");
            System.out.println("1. Add Person");
            System.out.println("2. View All Persons");
            System.out.println("3. Add Book");
            System.out.println("4. View All Books");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Person ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String pname = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Role (ADMIN/USER): ");
                        String role = sc.nextLine().toUpperCase();

                        Person person = new Person(pid, pname, email, role);
                        personService.addPerson(person);

                        System.out.println("Person Added Successfully!");
                        break;

                    case 2:
                        List<Person> allPersons = personService.getAll();
                        System.out.println("\n--- All Persons ---");
                        allPersons.forEach(System.out::println);
                        break;

                    case 3:


                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Publish Year: ");
                        int publishYear = sc.nextInt();
                        sc.nextLine();

                        Book book = new Book(title, author, publishYear, BookStatus.AVAILABLE);
                        bookService.addBook(book);

                        System.out.println("Book Added Successfully!");
                        break;

                    case 4:
                        List<Book> allBooks = bookService.getAllBooks();
                        System.out.println("\n--- All Books ---");
                        allBooks.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.print("Enter Person ID: ");
                        int issuePid = sc.nextInt();

                        System.out.print("Enter Book ID: ");
                        int issueBid = sc.nextInt();

                        // Check role
                        Person issuingPerson = personService.getById(issuePid);
                        if (!issuingPerson.getRole().equalsIgnoreCase("ADMIN")) {
                            System.out.println("Only ADMIN can issue books!");
                            break;
                        }

                        libraryService.borrowBook(issuePid, issueBid);
                        System.out.println("Book Issued Successfully!");
                        break;

                    case 6:
                        System.out.print("Enter Person ID: ");
                        int retPid = sc.nextInt();

                        System.out.print("Enter Book ID: ");
                        int retBid = sc.nextInt();

                        libraryService.returnBook(retPid, retBid);
                        System.out.println("Book Returned Successfully!");
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid Option! Try Again.");
                }
            } catch (SQLException | IdDoesNotFoundException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
            catch (DatabaseConnectionException e) {
                throw new RuntimeException(e);
            }
            catch (InvalidCredentialException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
