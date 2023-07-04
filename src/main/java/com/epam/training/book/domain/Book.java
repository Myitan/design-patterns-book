package com.epam.training.book.domain;

import com.epam.training.book.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Book {
    private final String title;
    private final List<Part> parts = new ArrayList<>();

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void addPart(Part part) {
        part.setParent(this);
        parts.add(part);
    }
}
