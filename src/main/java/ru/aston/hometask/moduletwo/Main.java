package ru.aston.hometask.moduletwo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    private static final int MIN_RELEASE_YEAR = 2000;
    private static final int BOOKS_LIMIT = 3;

    public static void main(String[] args) {

        StudentFileReader studentFileReader = new StudentFileReader();

        List<Student> students;

        try {
            students = studentFileReader.read("/students.txt");
        } catch (StudentFileReadException e) {
            logger.error("Ошибка при загрузке студентов", e);
            return;
        }

        students.forEach(student ->
                logger.info("Загружен студент: {}", student)
        );

        students.stream()
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getReleaseYear() > MIN_RELEASE_YEAR)
                .limit(BOOKS_LIMIT)
                .map(Book::getReleaseYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> logger.info("Год выпуска книги: {}", year),
                        () -> logger.info("Книга не найдена")
                );
    }
}
