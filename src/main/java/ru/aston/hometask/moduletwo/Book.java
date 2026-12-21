package ru.aston.hometask.moduletwo;

import java.util.Objects;

public class Book {

    private final String title;
    private final int pages;
    private final int releaseYear;
    private final String author;

    public Book(String title, String author, int releaseYear, int pages) {
        this.title = title;
        this.pages = pages;
        this.releaseYear = releaseYear;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Book book)) {
            return false;
        }

        return releaseYear == book.releaseYear
                && pages == book.pages
                && Objects.equals(title, book.title)
                && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, releaseYear, pages);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", author='" + author + '\'' +
                ", pages=" + pages +
                '}';
    }
}
