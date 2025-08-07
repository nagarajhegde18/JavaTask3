import java.util.ArrayList;
import java.util.List;

public class Library {
    private String name;
    private List<Book> books;
    private List<User> users;

    // Constructor
    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<User> getUsers() {
        return users;
    }

    // Method to add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book '" + book.getTitle() + "' added to the library.");
    }

    // Method to add a user to the library
    public void addUser(User user) {
        users.add(user);
        System.out.println("User '" + user.getName() + "' registered in the library.");
    }

    // Method to find a book by ISBN
    public Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    // Method to find a user by ID
    public User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // Method to issue a book
    public boolean issueBook(String isbn, String userId) {
        Book book = findBookByIsbn(isbn);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("Book with ISBN " + isbn + " not found.");
            return false;
        }

        if (user == null) {
            System.out.println("User with ID " + userId + " not found.");
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println("Book '" + book.getTitle() + "' is not available.");
            return false;
        }

        if (user.borrowBook(book)) {
            System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName() + ".");
            return true;
        }

        return false;
    }

    // Method to return a book
    public boolean returnBook(String isbn, String userId) {
        Book book = findBookByIsbn(isbn);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("Book with ISBN " + isbn + " not found.");
            return false;
        }

        if (user == null) {
            System.out.println("User with ID " + userId + " not found.");
            return false;
        }

        if (book.isAvailable()) {
            System.out.println("Book '" + book.getTitle() + "' is already available.");
            return false;
        }

        if (user.returnBook(book)) {
            System.out.println("Book '" + book.getTitle() + "' returned by " + user.getName() + ".");
            return true;
        }

        System.out.println("User " + user.getName() + " has not borrowed this book.");
        return false;
    }

    // Method to display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("\n=== All Books in " + name + " ===");
            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                System.out.println("\n" + (i + 1) + ". " + book.getTitle() + " by " + book.getAuthor());
                System.out.println("   ISBN: " + book.getIsbn());
                System.out.println("   Status: " + (book.isAvailable() ? "Available" : "Borrowed"));
            }
        }
    }

    // Method to display all users
    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered in the library.");
        } else {
            System.out.println("\n=== All Users in " + name + " ===");
            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                System.out.println("\n" + (i + 1) + ". " + user.getName());
                System.out.println("   User ID: " + user.getUserId());
                System.out.println("   Books Borrowed: " + user.getNumberOfBorrowedBooks());
            }
        }
    }

    // Method to display available books
    public void displayAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }

        if (availableBooks.isEmpty()) {
            System.out.println("No books available for borrowing.");
        } else {
            System.out.println("\n=== Available Books ===");
            for (int i = 0; i < availableBooks.size(); i++) {
                Book book = availableBooks.get(i);
                System.out.println((i + 1) + ". " + book.getTitle() + " by " + book.getAuthor() + " (ISBN: " + book.getIsbn() + ")");
            }
        }
    }

    // Method to display borrowed books
    public void displayBorrowedBooks() {
        List<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books) {
            if (!book.isAvailable()) {
                borrowedBooks.add(book);
            }
        }

        if (borrowedBooks.isEmpty()) {
            System.out.println("No books are currently borrowed.");
        } else {
            System.out.println("\n=== Borrowed Books ===");
            for (int i = 0; i < borrowedBooks.size(); i++) {
                Book book = borrowedBooks.get(i);
                System.out.println((i + 1) + ". " + book.getTitle() + " by " + book.getAuthor());
                System.out.println("   Borrowed by: " + book.getBorrowedBy().getName());
            }
        }
    }

    // Method to get library statistics
    public void displayLibraryStats() {
        int totalBooks = books.size();
        int availableBooks = 0;
        int borrowedBooks = 0;

        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }

        System.out.println("\n=== " + name + " Library Statistics ===");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Total Users: " + users.size());
    }
}
