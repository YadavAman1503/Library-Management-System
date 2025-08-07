public class User {
    private String name;
    private int id;
    private Book issuedBook;

    public User(String name, int id) {
        this.name = name;
        this.id = id;
        this.issuedBook = null;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public boolean hasIssuedBook() {
        return issuedBook != null;
    }

    public void issueBook(Book book) {
        this.issuedBook = book;
    }

    public Book returnBook() {
        Book returned = this.issuedBook;
        this.issuedBook = null;
        return returned;
    }

    @Override
    public String toString() {
        return "User ID: " + id + ", Name: " + name +
               (hasIssuedBook() ? ", Issued: " + issuedBook.getTitle() : ", No book issued");
    }
}
