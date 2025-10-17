package org.example;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Exemple {
    private Library library;
    private Book book1;
    private Book book2;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    @BeforeMethod
    public void setUp() {
        library = new Library();
        book1 = new Book("1984", "George Orwell", "123");
        book2 = new Book("BraveNewWorld", "AldousHuxley", "456");
        System.setOut(new PrintStream(outputStream)); // Перенаправляем System.out для проверки вывода
    }

    @Test
    public void testBorrowBook_AlreadyBorrowed() {
        library.addBook(book1);
        library.borrowBook("123");
        outputStream.reset();
        library.borrowBook("123");

        Assert.assertTrue(outputStream.toString().contains("Книга уже одолжена"));
    }

    @Test
    public void testAddBook() {
        library.addBook(book1);
        Assert.assertTrue(outputStream.toString().contains("Книга добавлена"));
    }

    @Test
    public void testListAvailableBooks() {
        library.addBook(book1);
        library.addBook(book2);
        outputStream.reset();
        library.listAvailableBooks();

        String output = outputStream.toString();
        Assert.assertTrue(output.contains("Автор: George Orwell"));
        Assert.assertTrue(output.contains("Автор: AldousHuxley"));
    }

}
