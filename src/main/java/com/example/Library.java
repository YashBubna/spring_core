package com.example;

import java.util.List;

public class Library {
    private String name;
    private Member member;
    private List<Book> books;

    public void setName(String name) {
        this.name = name;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public void printDetails() {
        System.out.println("Library: " + name);
        System.out.println("Member: " + member);
        System.out.println("Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
