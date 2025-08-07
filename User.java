import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Book> issuedBooks;

    public User(String name) {
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Book> getIssuedBooks() {
        return issuedBooks;
    }

    public void issueBook(Book book) {
        issuedBooks.add(book);
        book.issue();
    }

    public boolean returnBook(String bookTitle) {
        for (Book book : issuedBooks) {
            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
                book.returnBook();
                issuedBooks.remove(book);
                return true;
            }
        }
        return false;
    }
}
