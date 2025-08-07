public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;
    private User borrowedBy;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
        this.borrowedBy = null;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public User getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(User borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    // Method to borrow book
    public boolean borrowBook(User user) {
        if (isAvailable) {
            this.isAvailable = false;
            this.borrowedBy = user;
            return true;
        }
        return false;
    }

    // Method to return book
    public boolean returnBook() {
        if (!isAvailable) {
            this.isAvailable = true;
            this.borrowedBy = null;
            return true;
        }
        return false;
    }

    // Override toString method for better display
    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Borrowed by " + borrowedBy.getName();
        return "Title: " + title + 
               "\nAuthor: " + author + 
               "\nISBN: " + isbn + 
               "\nStatus: " + status;
    }
}
