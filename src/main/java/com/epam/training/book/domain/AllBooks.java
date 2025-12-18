package com.epam.training.book.domain;

import com.epam.training.book.Text;

import java.util.ArrayList;
import java.util.List;

public class AllBooks implements Text {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public int getNumberOfWords() {
            int total = 0;
            for (Book book : books){
                total += book.getNumberOfWords();
            }
            return total;
    }

    public List<Verse> getVersesContainingWord(String searchWord) {
        List<Verse> result = new ArrayList<>();
        for (Book book: books){
            List<Verse> bookVerses = book.getVersesContainingWord(searchWord);
            if (!bookVerses.isEmpty()) {
                result.addAll(bookVerses);
            }
        }
        return result;
    }
}
