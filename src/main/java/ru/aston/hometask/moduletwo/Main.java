package ru.aston.hometask.moduletwo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Main.class.getResourceAsStream("/students.txt")))) {

            String line;
            String name = null;

            List<Book> books = new ArrayList<>();

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    if (name != null) {
                        students.add(new Student(name, books));
                        name = null;
                        books = new ArrayList<>();
                    }
                } else if (name == null) {
                    name = line;
                } else {
                    String[] data = line.split(";");

                    books.add(new Book(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Integer.parseInt(data[3])
                    ));
                }
            }

            if (name != null) {
                students.add(new Student(name, books));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted()
                .distinct()
                .filter(book -> book.getReleaseYear() > 2000)
                .limit(3)
                .map(Book::getReleaseYear)
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Книга не найдена")
                );

    }
}
