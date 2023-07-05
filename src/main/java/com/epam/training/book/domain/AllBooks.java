package com.epam.training.book.domain;

import java.util.ArrayList;
import java.util.List;

public class AllBooks {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public int getNumberOfWords() {
        return 0;
    }

    public List<Verse> getVersesContainingWord(String searchWord) {
        return new ArrayList<>();
    }
}
