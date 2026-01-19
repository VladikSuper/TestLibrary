package library.model;

public class Book {
    private int id;
    private final String title;
    private final String author;
    private final int yearOfPublication;
    private final String genre;
    private boolean isFree;
    private int counter;

    public Book(int id, String title, String author, int yearOfPublication, String genre,  boolean isFree) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
        this.genre = genre;
        this.isFree = true;
        counter = 0;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public String getGenre() {
        return genre;
    }

    public void print() {
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Год издания: " + yearOfPublication);
        System.out.println("Жанр: " + genre);
    }

    public void printBookInLine() {
        System.out.println(getTitle() + " - " + getAuthor() + " (" + getYearOfPublication() + ")");

    }

    public void increaseCounter() {
        counter++;
    }

    public int getCounter() {
        return counter;
    }

    public void ChangeIsFree() {
        isFree = !isFree;
    }

    public boolean isFree() {
        return isFree;
    }
}
