package ru.komov.library.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Book {
    private int book_id;
    private Integer person_id;

    @NotEmpty(message = "У книги обязательно должно быть название")
    private String title;

    @NotEmpty(message = "У книги обязательно должно быть автор")
    private String avtor;

    @Min(value = 0, message = "age should be greater then 0")
    private int year_book;

    public Book() {
    }

    public Book(int book_id, Integer person_id, String title, String avtor, int year_book) {
        this.book_id = book_id;
        this.person_id = person_id;
        this.title = title;
        this.avtor = avtor;
        this.year_book = year_book;
    }

    public int getBook_id() {
        return book_id;
    }

    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }

    public Integer getPerson_id() {
        return person_id;
    }

    public void setPerson_id(Integer person_id) {
        this.person_id = person_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAvtor() {
        return avtor;
    }

    public void setAvtor(String avtor) {
        this.avtor = avtor;
    }

    public int getYear_book() {
        return year_book;
    }

    public void setYear_book(int year_book) {
        this.year_book = year_book;
    }
}
