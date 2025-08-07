import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void showBooks() {
        System.out.println("\nAvailable Books:");
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void showUsers() {
        System.out.println("\nRegistered Users:");
        if (users.isEmpty()) {
            System.out.println("No users registered.");
        }
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void issueBook(String bookTitle, int userId) {
        Book bookToIssue = null;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(bookTitle) && !b.isIssued()) {
                bookToIssue = b;
                break;
            }
        }

        if (bookToIssue == null) {
            System.out.println("Book not available or already issued.");
            return;
        }

        for (User user : users) {
            if (user.getId() == userId) {
                if (user.hasIssuedBook()) {
                    System.out.println("User already has a book issued.");
                    return;
                }
                bookToIssue.issue();
                user.issueBook(bookToIssue);
                System.out.println("Book issued successfully to " + user.getName());
                return;
            }
        }

        System.out.println("User not found.");
    }

    public void returnBook(int userId) {
        for (User user : users) {
            if (user.getId() == userId && user.hasIssuedBook()) {
                Book book = user.returnBook();
                book.returnBook();
                System.out.println("Book returned successfully by " + user.getName());
                return;
            }
        }

        System.out.println("No issued book found for user.");
    }

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        System.out.println("📚 Welcome to Library Management System 📚");

        // Get number of books
        int bookCount = 0;
        while (true) {
            System.out.print("Enter number of books to add: ");
            if (scanner.hasNextInt()) {
                bookCount = scanner.nextInt();
                scanner.nextLine(); // consume newline
                break;
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.nextLine(); // discard invalid input
            }
        }

        for (int i = 0; i < bookCount; i++) {
            System.out.println("\nEnter details for book " + (i + 1));
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            library.addBook(new Book(title, author));
        }

        // Get number of users
        int userCount = 0;
        while (true) {
            System.out.print("Enter number of users to register: ");
            if (scanner.hasNextInt()) {
                userCount = scanner.nextInt();
                scanner.nextLine();
                break;
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }

        for (int i = 0; i < userCount; i++) {
            System.out.println("\nEnter details for user " + (i + 1));
            System.out.print("Name: ");
            String name = scanner.nextLine();

            int id = 0;
            while (true) {
                System.out.print("User ID (integer): ");
                if (scanner.hasNextInt()) {
                    id = scanner.nextInt();
                    scanner.nextLine();
                    break;
                } else {
                    System.out.println("❌ Invalid input. Please enter a number.");
                    scanner.nextLine();
                }
            }

            library.addUser(new User(name, id));
        }

        // Menu loop
        int choice = -1;
        do {
            System.out.println("\n===== 📖 MENU =====");
            System.out.println("1. Show all books");
            System.out.println("2. Show all users");
            System.out.println("3. Issue a book");
            System.out.println("4. Return a book");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid choice. Try again.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    library.showBooks();
                    break;
                case 2:
                    library.showUsers();
                    break;
                case 3:
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    if (scanner.hasNextInt()) {
                        int uid = scanner.nextInt();
                        scanner.nextLine();
                        library.issueBook(title, uid);
                    } else {
                        System.out.println("❌ Invalid ID.");
                        scanner.nextLine();
                    }
                    break;
                case 4:
                    System.out.print("Enter User ID: ");
                    if (scanner.hasNextInt()) {
                        int returnId = scanner.nextInt();
                        scanner.nextLine();
                        library.returnBook(returnId);
                    } else {
                        System.out.println("❌ Invalid ID.");
                        scanner.nextLine();
                    }
                    break;
                case 0:
                    System.out.println("👋 Exiting Library System. Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid option. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
