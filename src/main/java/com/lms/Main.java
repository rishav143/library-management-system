package com.lms;

import com.lms.model.Book;
import com.lms.model.Patron;
import com.lms.observer.BookAvailabilityNotifier;
import com.lms.observer.PatronNotifier;
import com.lms.repository.BookRepository;
import com.lms.repository.InMemoryBookRepository;
import com.lms.repository.InMemoryLoanRepository;
import com.lms.repository.InMemoryPatronRepository;
import com.lms.repository.LoanRepository;
import com.lms.repository.PatronRepository;
import com.lms.service.LendingService;
import com.lms.service.LibraryService;
import com.lms.strategy.SearchByAuthor;
import com.lms.strategy.SearchByISBN;
import com.lms.strategy.SearchByTitle;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        BookRepository bookRepository = new InMemoryBookRepository();
        PatronRepository patronRepository = new InMemoryPatronRepository();
        LoanRepository loanRepository = new InMemoryLoanRepository();

        LibraryService libraryService = new LibraryService(bookRepository, patronRepository);
        LendingService lendingService = new LendingService(bookRepository, patronRepository, loanRepository);

        BookAvailabilityNotifier notifier = new BookAvailabilityNotifier();
        notifier.addObserver(new PatronNotifier());

        while (true) {
            printMenu();
            String input = readLine("> ");
            int choice;
            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1 -> addBookFlow(libraryService);
                    case 2 -> registerPatronFlow(libraryService);
                    case 3 -> searchBooksFlow(libraryService);
                    case 4 -> checkoutFlow(lendingService, bookRepository, patronRepository);
                    case 5 -> returnFlow(lendingService, bookRepository, notifier);
                    case 6 -> reserveFlow(bookRepository, patronRepository);
                    case 0 -> {
                        System.out.println("Goodbye!");
                        SC.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== LIBRARY MENU =====");
        System.out.println("1. Add Book");
        System.out.println("2. Register Patron");
        System.out.println("3. Search Book");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. Reserve Book");
        System.out.println("0. Exit");
    }

    private static void addBookFlow(LibraryService libraryService) {
        String isbn = readLine("ISBN: ");
        String title = readLine("Title: ");
        String author = readLine("Author: ");
        int year;
        try {
            year = Integer.parseInt(readLine("Year: ").trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid year. Aborting add book.");
            return;
        }
        libraryService.addBook(new Book(isbn, title, author, year));
        System.out.println("Book added!");
    }

    private static void registerPatronFlow(LibraryService libraryService) {
        String id = readLine("Patron ID: ");
        String name = readLine("Name: ");
        String email = readLine("Email: ");
        libraryService.registerPatron(new Patron(id, name, email));
        System.out.println("Patron registered!");
    }

    private static void searchBooksFlow(LibraryService libraryService) {
        System.out.println("Search by: 1.Title  2.Author  3.ISBN");
        int type;
        try {
            type = Integer.parseInt(readLine("Choice: ").trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice.");
            return;
        }
        String keyword = readLine("Keyword: ");
        List<Book> results;
        switch (type) {
            case 1 -> results = libraryService.searchBooks(new SearchByTitle(), keyword);
            case 2 -> results = libraryService.searchBooks(new SearchByAuthor(), keyword);
            case 3 -> results = libraryService.searchBooks(new SearchByISBN(), keyword);
            default -> {
                System.out.println("Invalid search type.");
                return;
            }
        }
        if (results == null || results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        results.forEach(b -> System.out.printf("%s | %s | %s | %d%n", b.getIsbn(), b.getTitle(), b.getAuthor(), b.getPublicationYear()));
    }

    private static void checkoutFlow(LendingService lendingService, BookRepository bookRepository, PatronRepository patronRepository) {
        String isbn = readLine("ISBN: ");
        String patronId = readLine("Patron ID: ");
        Optional<Book> bookOpt = bookRepository.findByIsbn(isbn);
        if (bookOpt.isEmpty()) {
            System.out.println("Book not found.");
            return;
        }
        if (patronRepository.findById(patronId).isEmpty()) {
            System.out.println("Patron not found.");
            return;
        }
        lendingService.checkoutBook(isbn, patronId);
        System.out.println("Book checked out!");
    }

    private static void returnFlow(LendingService lendingService, BookRepository bookRepository, BookAvailabilityNotifier notifier) {
        String isbn = readLine("ISBN: ");
        String patronId = readLine("Patron ID: ");
        Optional<Book> bookOpt = bookRepository.findByIsbn(isbn);
        if (bookOpt.isEmpty()) {
            System.out.println("Book not found.");
            return;
        }
        lendingService.returnBook(isbn, patronId);
        Book returnedBook = bookOpt.get();
        String next = returnedBook.nextReservation();
        if (next != null) {
            notifier.notifyObserver(next, isbn);
        }
        System.out.println("Book returned!");
    }

    private static void reserveFlow(BookRepository bookRepository, PatronRepository patronRepository) {
        String isbn = readLine("ISBN: ");
        String patronId = readLine("Patron ID: ");
        Optional<Book> bookOpt = bookRepository.findByIsbn(isbn);
        if (bookOpt.isEmpty()) {
            System.out.println("Book not found.");
            return;
        }
        if (patronRepository.findById(patronId).isEmpty()) {
            System.out.println("Patron not found.");
            return;
        }
        Book book = bookOpt.get();
        book.addReservation(patronId);
        System.out.println("Book reserved!");
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }

}
