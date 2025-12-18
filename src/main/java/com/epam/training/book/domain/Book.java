package com.epam.training.book.domain;

import com.epam.training.book.Text;

import java.util.ArrayList;
import java.util.List;

public class Book implements Text {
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

    @Override
    public int getNumberOfWords() {
        int total = 0;
        for (Part part: parts){
            total += part.getNumberOfWords();
        }
        return total;
    }

    @Override
    public List<Verse> getVersesContainingWord(String word) {
        List<Verse> result = new ArrayList<>();
        for (Part part: parts){
            List<Verse> partVerses = part.getVersesContainingWord(word);
            if (!partVerses.isEmpty()) {
                result.addAll(partVerses);
            }
        }
        return result;
    }
}
