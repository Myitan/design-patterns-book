package com.epam.training.book.domain;

import com.epam.training.book.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AllBooks {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

}
