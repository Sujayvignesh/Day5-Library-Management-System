
package com.example.library;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class BookRepository extends GenericRepository<Book> {

    public List<Book> getBooksSortedByTitle() {
        return getAllSorted(
                Comparator.comparing(Book::getTitle,
                        String.CASE_INSENSITIVE_ORDER)
        );
    }

    public Set<Book> getUniqueBooks() {
        return getUniqueItems();
    }
}
