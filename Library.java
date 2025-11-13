import java.util.*;

public class Library {
    private List<Book> books;
    private List<Email> subscribers;

    public Library() {
        this.books = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addSubscriber(Email email) {
        subscribers.add(email);
    }

    public void removeSubscriber(Email email) {
        subscribers.remove(email);
    }

    public List<Email> getSubscribers() {
        return subscribers;
    }
    
}
