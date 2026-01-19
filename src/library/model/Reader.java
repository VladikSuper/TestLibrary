package library.model;

import java.util.List;

public class Reader {
    private int id;
    private final String name;
    private final String email;
    private List<Book> books;

    public Reader(int id, String name, String email, List<Book> listBooks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.books = listBooks;
    }

    public int getId() {return id;}

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Book> getListBooks() {
        return books;
    }

    public void addBookForReader (Book Book) {
        Book.ChangeIsFree();
        Book.increaseCounter();
        books.add(Book);
    }

    public void removeBookForReader (Book Book) {
        Book.ChangeIsFree();
        books.remove(Book);
    }

    public void print() {
        System.out.println("Название: " + name);
        System.out.println("Автор: " + email);
    }

    public boolean сontainsBook(Book book) {
       return books.contains(book);
    }
}
