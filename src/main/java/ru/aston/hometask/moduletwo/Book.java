package ru.aston.hometask.moduletwo;

import java.util.Objects;

class Book implements Comparable<Book> {

    private String title;
    private int pages;
    private int releaseYear;
    private String author;

    public Book(String title, String author, int releaseYear, int pages) {
        this.title = title;
        this.pages = pages;
        this.releaseYear = releaseYear;
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    @Override
    public int compareTo(Book book) {
        return Integer.compare(this.pages, book.pages);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Book book)) {
            return false;
        }

        return releaseYear == book.releaseYear && pages == book.pages
                && Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + "\'" +
                ", releaseDate='" + releaseYear + "\'" +
                ", author='" + author + "\'" +
                ", pages='" + pages +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, releaseYear, pages);
    }
}
