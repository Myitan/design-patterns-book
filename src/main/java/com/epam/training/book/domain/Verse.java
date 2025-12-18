package com.epam.training.book.domain;

import com.epam.training.book.Text;

import java.util.ArrayList;
import java.util.List;

public class Verse implements Text {
    private Part parent;
    private final int number;
    private final String content;

    public Verse(int number, String content) {
        this.number = number;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public int getNumber() {
        return number;
    }

    public void setParent(Part parent) {
        this.parent = parent;
    }

    protected boolean containsWord(String targetWord) {
        if (content == null || targetWord == null || targetWord.isEmpty()) {
            return false;
        }

        String clean = content.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").trim();
        if (clean.isEmpty()) {
            return false;
        }

        String[] words = clean.split("\\s+");
        for (String word : words) {
            if (!word.isEmpty() && word.equals(targetWord.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public String format() {
        Book book = parent.getParent();
        String bookName = book.getTitle();
        int partNumber = parent.getNumber();
        int number = this.getNumber();
        return String.format("%s %d,%d \"%s\"",bookName,partNumber, number,content);
    }

    @Override
    public int getNumberOfWords() {
        if (content == null || content.trim().isEmpty()) {
            return 0;
        }

        String clean = content.replaceAll("[^\\w\\s]", " ").trim();
        if (clean.isEmpty()) {
            return 0;
        }

        String[] words = clean.split("\\s+");
        int count = 0;
        for (String word : words) {
            if (!word.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    @Override
    public List<Verse> getVersesContainingWord(String word) {
        if (containsWord(word)) {
            List<Verse> result = new ArrayList<>(1);
            result.add(this);
            return result;
        }
        return new ArrayList<>();
    }

    private String[] cleanWords(){
        String clean = content.replaceAll("[^\\w\\s]+"," ");
        return clean.trim().split("\\s+");
    }
}
