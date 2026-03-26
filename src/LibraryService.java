import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private static LibraryService instance;

    private List<BookInterface> books = new ArrayList<>();
    private List<LibraryObserver> observers = new ArrayList<>();

    private LibraryService() {}

    public static LibraryService getInstance() {
        if (instance == null) {
            instance = new LibraryService();
        }
        return instance;
    }

    public void addObserver(LibraryObserver observer) {
        observers.add(observer);
    }

    public void addBook(BookInterface book) {
        books.add(book);
    }

    public BookInterface findBook(String title) {
        for (BookInterface book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void borrowBook(String title, User user) {
        BookInterface book = findBook(title);
        if (book != null) {
            book.borrowBook(user);
            notifyBorrowed(title, user.getName());
        } else {
            System.out.println("Book not found.");
        }
    }

    public void returnBook(String title) {
        BookInterface book = findBook(title);
        if (book != null) {
            book.returnBook();
            notifyReturned(title);
        } else {
            System.out.println("Book not found.");
        }
    }

    private void notifyBorrowed(String title, String userName) {
        for (LibraryObserver observer : observers) {
            observer.onBookBorrowed(title, userName);
        }
    }

    private void notifyReturned(String title) {
        for (LibraryObserver observer : observers) {
            observer.onBookReturned(title);
        }
    }
}
