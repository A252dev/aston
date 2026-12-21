package ru.aston.hometask.moduletwo;

import java.util.Comparator;
import java.util.List;

public class Main {

    private static final int MIN_RELEASE_YEAR = 2000;
    private static final int BOOKS_LIMIT = 3;

    public static void main(String[] args) {

        StudentFileReader studentFileReader = new StudentFileReader();

        List<Student> students = studentFileReader.read("/students.txt");

        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getReleaseYear() > MIN_RELEASE_YEAR)
                .limit(BOOKS_LIMIT)
                .map(Book::getReleaseYear)
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Книга не найдена")
                );
    }
}
