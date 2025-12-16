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

    public String format() {
        Book book = parent.getParent();
        String bookName = book.getTitle();
        int partNumber = parent.getNumber();
        int number = this.getNumber();
        return String.format("%s %d,%d \"%s\"",bookName,partNumber, number,content);
    }

    @Override
    public int getNumberOfWords() {
        String[] words = cleanWords();
        int count = 0;
        for (String word : words){
            if (!word.trim().isEmpty()){
                count++;
            }
        }
        return count;
    }

    @Override
    public List<Verse> getVersesContainingWord(String word) {
        List<Verse> result = new ArrayList<>();
        String[] words = cleanWords();
        for (String x : words){
            if (x.equals(word)){
                result.add(this);
                break;
            }
        }
        return result;
    }

    private String[] cleanWords(){
        String clean = content.replaceAll("[^\\w\\s]+"," ");
        return clean.trim().split("\\s+");
    }
}
