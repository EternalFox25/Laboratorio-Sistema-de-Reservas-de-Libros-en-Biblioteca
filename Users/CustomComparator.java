package Users;

import java.util.Comparator;

public class CustomComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        return Boolean.compare(b1.getAvailable(), b2.getAvailable());
    }
} 