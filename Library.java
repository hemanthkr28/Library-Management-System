import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
    }

    public void addUser(String name) {
        users.add(new User(name));
    }

    public void viewAvailableBooks() {
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println(book);
            }
        }
    }

    public void viewIssuedBooks() {
        for (Book book : books) {
            if (book.isIssued()) {
                System.out.println(book);
            }
        }
    }

    public User findUser(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    public Book findAvailableBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && !book.isIssued()) {
                return book;
            }
        }
        return null;
    }

    public boolean issueBook(String userName, String bookTitle) {
        User user = findUser(userName);
        Book book = findAvailableBook(bookTitle);
        if (user != null && book != null) {
            user.issueBook(book);
            return true;
        }
        return false;
    }

    public boolean returnBook(String userName, String bookTitle) {
        User user = findUser(userName);
        if (user != null) {
            return user.returnBook(bookTitle);
        }
        return false;
    }
}
