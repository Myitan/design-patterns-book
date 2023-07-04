package com.epam.training.book.domain;

import java.util.ArrayList;
import java.util.List;

public class Part {
    private Book parent;
    private final int number;
    private final List<Verse> verses = new ArrayList<>();

    public Part(int number) {
        this.number = number;
    }

    public void setParent(Book parent) {
        this.parent = parent;
    }

    public int getNumber() {
        return number;
    }

    public void addVerse(Verse verse) {
        verse.setParent(this);
        verses.add(verse);
    }

}
