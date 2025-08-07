import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String userId;
    private List<Book> borrowedBooks;

    // Constructor
    public User(String name, String userId) {
        this.name = name;
        this.userId = userId;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Method to borrow a book
    public boolean borrowBook(Book book) {
        if (book.borrowBook(this)) {
            borrowedBooks.add(book);
            return true;
        }
        return false;
    }

    // Method to return a book
    public boolean returnBook(Book book) {
        if (borrowedBooks.contains(book) && book.returnBook()) {
            borrowedBooks.remove(book);
            return true;
        }
        return false;
    }

    // Method to check if user has borrowed a specific book
    public boolean hasBorrowedBook(Book book) {
        return borrowedBooks.contains(book);
    }

    // Method to get number of books borrowed
    public int getNumberOfBorrowedBooks() {
        return borrowedBooks.size();
    }

    // Method to display all borrowed books
    public void displayBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println(name + " has not borrowed any books.");
        } else {
            System.out.println(name + "'s borrowed books:");
            for (int i = 0; i < borrowedBooks.size(); i++) {
                Book book = borrowedBooks.get(i);
                System.out.println((i + 1) + ". " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    // Override toString method for better display
    @Override
    public String toString() {
        return "User ID: " + userId + 
               "\nName: " + name + 
               "\nBooks Borrowed: " + borrowedBooks.size();
    }
}
