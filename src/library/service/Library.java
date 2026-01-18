import java.util.*;
import java.util.function.Predicate;

public class Library {
    List<Book> books = new ArrayList<Book>();
    List<Reader> readers = new ArrayList<Reader>();
    DatabaseHandler db = new DatabaseHandler();

    Library(List<Book> books, List<Reader> readers) {
        this.books = books;
        this.readers = readers;
    }

    public void addBook() {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите название книги: ");
        String tempTitle = in.nextLine();
        System.out.print("Введите имя автора: ");
        String tempAuthor = in.nextLine();
        System.out.print("Введите год издания книги: ");
        int tempYear = in.nextInt();
        in.nextLine();
        System.out.print("Введите жанр книги: ");
        String tempPublisher = in.nextLine();

        db.insertBook(tempTitle, tempAuthor, tempYear, tempPublisher, true);
    }

    public void addReader() {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите имя читателя: ");
        String tempName = in.nextLine();
        System.out.print("Введите email: ");
        String tempEmail = in.nextLine();

        db.insertReader(tempName, tempEmail);
    }

    public Book findBook(nameColumnsBooks nameColumnsBooks, String findValue) throws BookNotFoundException {
        return db.findBook(nameColumnsBooks, findValue);
    }

    public Reader findReader(nameColumnsReaders nameColumnsReaders, String findValue) throws ReaderNotFoundException {
        return db.findReader(nameColumnsReaders,  findValue);
    }

    public List<Book> sortedForKey(nameColumnsBooks sortKey) {
        return db.getAllBooksSorted(sortKey);
    }


    public void returnBook(Book book) throws BookNotFoundException {
        db.returnBook(book);
    }

    public void giveBookReader(Book book, Reader reader) throws BookIsMissingException {
        db.giveBookReader(book, reader);
    }

    public Set<String> setAllAuthor() {
        return db.setAllAuthors();
    }


    public List<Book> showAllBooks() {
        return db.showAllBooks();
    }

    public List<Reader> showAllReader(){
        return db.showAllReaders();
    }
}
