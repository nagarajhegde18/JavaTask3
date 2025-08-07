import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        // Create a library
        Library library = new Library("Central Library");
        
        // Add some books to the library
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "978-0446310789");
        Book book3 = new Book("1984", "George Orwell", "978-0451524935");
        Book book4 = new Book("Pride and Prejudice", "Jane Austen", "978-0141439518");
        Book book5 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928241");
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        
        // Add some users to the library
        User user1 = new User("John Doe", "U001");
        User user2 = new User("Jane Smith", "U002");
        User user3 = new User("Mike Johnson", "U003");
        
        library.addUser(user1);
        library.addUser(user2);
        library.addUser(user3);
        
        // Display initial library state
        System.out.println("\n" + "=".repeat(50));
        System.out.println("WELCOME TO " + library.getName().toUpperCase());
        System.out.println("=".repeat(50));
        
        library.displayLibraryStats();
        library.displayAllBooks();
        library.displayAllUsers();
        
        // Demonstrate book issuing
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DEMONSTRATING BOOK ISSUING");
        System.out.println("=".repeat(50));
        
        // Issue books to users
        library.issueBook("978-0743273565", "U001"); // The Great Gatsby to John
        library.issueBook("978-0446310789", "U002"); // To Kill a Mockingbird to Jane
        library.issueBook("978-0451524935", "U001"); // 1984 to John
        library.issueBook("978-0141439518", "U003"); // Pride and Prejudice to Mike
        
        // Try to issue an already borrowed book
        library.issueBook("978-0743273565", "U003"); // Should fail
        
        // Try to issue a non-existent book
        library.issueBook("999-9999999999", "U001"); // Should fail
        
        // Try to issue to a non-existent user
        library.issueBook("978-0547928241", "U999"); // Should fail
        
        // Display library state after issuing
        System.out.println("\n" + "=".repeat(50));
        System.out.println("LIBRARY STATE AFTER ISSUING BOOKS");
        System.out.println("=".repeat(50));
        
        library.displayLibraryStats();
        library.displayAvailableBooks();
        library.displayBorrowedBooks();
        
        // Show user's borrowed books
        System.out.println("\n" + "=".repeat(50));
        System.out.println("USERS' BORROWED BOOKS");
        System.out.println("=".repeat(50));
        
        user1.displayBorrowedBooks();
        user2.displayBorrowedBooks();
        user3.displayBorrowedBooks();
        
        // Demonstrate book returning
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DEMONSTRATING BOOK RETURNING");
        System.out.println("=".repeat(50));
        
        // Return some books
        library.returnBook("978-0743273565", "U001"); // John returns The Great Gatsby
        library.returnBook("978-0446310789", "U002"); // Jane returns To Kill a Mockingbird
        
        // Try to return a book that's already available
        library.returnBook("978-0743273565", "U001"); // Should fail
        
        // Try to return a book by wrong user
        library.returnBook("978-0451524935", "U002"); // Should fail
        
        // Try to return a non-existent book
        library.returnBook("999-9999999999", "U001"); // Should fail
        
        // Display final library state
        System.out.println("\n" + "=".repeat(50));
        System.out.println("FINAL LIBRARY STATE");
        System.out.println("=".repeat(50));
        
        library.displayLibraryStats();
        library.displayAvailableBooks();
        library.displayBorrowedBooks();
        
        // Show final user states
        System.out.println("\n" + "=".repeat(50));
        System.out.println("FINAL USER STATES");
        System.out.println("=".repeat(50));
        
        user1.displayBorrowedBooks();
        user2.displayBorrowedBooks();
        user3.displayBorrowedBooks();
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("LIBRARY MANAGEMENT SYSTEM DEMONSTRATION COMPLETE");
        System.out.println("=".repeat(50));
        
        // Interactive menu (optional)
        System.out.println("\nWould you like to try the interactive menu? (y/n)");
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine().toLowerCase();
        
        if (choice.equals("y") || choice.equals("yes")) {
            runInteractiveMenu(library, scanner);
        }
        
        scanner.close();
    }
    
    // Interactive menu method
    private static void runInteractiveMenu(Library library, Scanner scanner) {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("INTERACTIVE LIBRARY MANAGEMENT MENU");
            System.out.println("=".repeat(50));
            System.out.println("1. Display all books");
            System.out.println("2. Display available books");
            System.out.println("3. Display borrowed books");
            System.out.println("4. Display all users");
            System.out.println("5. Display library statistics");
            System.out.println("6. Issue a book");
            System.out.println("7. Return a book");
            System.out.println("8. Add a new book");
            System.out.println("9. Add a new user");
            System.out.println("10. Show user's borrowed books");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            int menuChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (menuChoice) {
                case 0:
                    System.out.println("Thank you for using the Library Management System!");
                    return;
                case 1:
                    library.displayAllBooks();
                    break;
                case 2:
                    library.displayAvailableBooks();
                    break;
                case 3:
                    library.displayBorrowedBooks();
                    break;
                case 4:
                    library.displayAllUsers();
                    break;
                case 5:
                    library.displayLibraryStats();
                    break;
                case 6:
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    library.issueBook(isbn, userId);
                    break;
                case 7:
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String returnUserId = scanner.nextLine();
                    library.returnBook(returnIsbn, returnUserId);
                    break;
                case 8:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String newIsbn = scanner.nextLine();
                    Book newBook = new Book(title, author, newIsbn);
                    library.addBook(newBook);
                    break;
                case 9:
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter user ID: ");
                    String newUserId = scanner.nextLine();
                    User newUser = new User(name, newUserId);
                    library.addUser(newUser);
                    break;
                case 10:
                    System.out.print("Enter User ID: ");
                    String searchUserId = scanner.nextLine();
                    User searchUser = library.findUserById(searchUserId);
                    if (searchUser != null) {
                        searchUser.displayBorrowedBooks();
                    } else {
                        System.out.println("User not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
