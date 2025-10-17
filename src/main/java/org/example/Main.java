package org.example;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library libra = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Введите функцию");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Введите название:");
                    String bookTitle = sc.next();
                    System.out.print("Введите автора книги:");
                    String bookAuthor = sc.next();
                    System.out.print("Введите isbn книги:");
                    String bookIsbn = sc.next();
                    Book newBook = new Book(bookTitle, bookAuthor, bookIsbn);
                    libra.addBook(newBook);
                    break;
                case 2:
                    System.out.print("Введите isbn искомой книги:");
                    bookIsbn = sc.next();
                    libra.borrowBook(bookIsbn);
                    break;
                case 3:
                    System.out.print("Введите isbn искомой книги:");
                    bookIsbn = sc.next();
                    libra.returnBook(bookIsbn);
                    break;
                case 4:
                    libra.listAvailableBooks();
            }
        }while(choice != 0);
    }
}

class Book{
    String title;
    String author;
    String isbn;
    boolean isAvailable;

    public Book(String title, String author, String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public String getIsbn(){
        return isbn;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void setAvailable(boolean available){
        isAvailable = available;
    }

}

class Library{
    List<Book> lib;

    public Library(){
        this.lib = new ArrayList<>();
    }

    public void addBook(Book book){
        lib.add(book);
        System.out.println("Книга добавлена");
    }

    private Book findByIsbn(String isbn){
        for(Book book : lib){
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }
        return null;
    }

    public void borrowBook(String isbn){
        Book book = findByIsbn(isbn);
        if(book == null){
            System.out.print("Книга с данным isbn не найдена");
            return;
        }
        if(!book.isAvailable){
            System.out.print("Книга уже одолжена");
            return;
        }
        book.setAvailable(false);
        System.out.print("Книга взята");
    }

    public void returnBook(String isbn){
        Book book = findByIsbn(isbn);
        if(book == null){
            System.out.print("Книга с данным isbn не найдена");
            return;
        }
        if (book.isAvailable){
            System.out.print("Книга уже доступна");
            return;
        }
        book.setAvailable(true);
        System.out.print("Книга возвращена в библиотеку");
    }

    public void listAvailableBooks(){
        for(Book book : lib){
            System.out.print("Автор: " + book.author + ", Название: " + book.title + ", Isbn: " + book.isbn);
        }
    }


}