package ru.aston.hometask.moduletwo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StudentFileReader {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentFileReader.class);

    public List<Student> read(String fileName) {

        logger.info("Начало чтения файла: {}", fileName);

        List<Student> students = new ArrayList<>();

        InputStream inputStream = StudentFileReader.class
                .getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new StudentFileReadException(
                    "Файл не найден: " + fileName
            );
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;
            String name = null;
            List<Book> books = new ArrayList<>();

            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    if (name != null) {
                        addStudent(students, name, books);
                        name = null;
                        books = new ArrayList<>();
                    }
                } else if (name == null) {
                    name = line;
                } else {
                    books.add(parseBook(line, lineNumber));
                }
            }

            if (name != null) {
                addStudent(students, name, books);
            }

        } catch (IOException e) {
            throw new StudentFileReadException(
                    "Ошибка при чтении файла: " + fileName, e
            );
        }

        logger.info("Чтение файла завершено. Загружено студентов: {}",
                students.size());

        return students;
    }

    private void addStudent(
            List<Student> students,
            String name,
            List<Book> books) {

        students.add(new Student(name, books));
    }

    private Book parseBook(String line, int lineNumber) {

        String[] data = line.split(";", -1);

        if (data.length != 4) {
            throw new StudentFileReadException(
                    "Некорректный формат книги в строке "
                            + lineNumber
            );
        }

        try {
            return new Book(
                    data[0].trim(),
                    data[1].trim(),
                    Integer.parseInt(data[2].trim()),
                    Integer.parseInt(data[3].trim())
            );
        } catch (NumberFormatException e) {
            throw new StudentFileReadException(
                    "Некорректные числовые данные в строке "
                            + lineNumber, e
            );
        }
    }
}
