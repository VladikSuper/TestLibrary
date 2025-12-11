import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Library {
    List<Book> books = new ArrayList<Book>();
    List<Reader> readers = new ArrayList<Reader>();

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

        books.add(new Book(tempTitle, tempAuthor, tempYear, tempPublisher));
    }

    public void addReader() {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите имя читателя: ");
        String tempName = in.nextLine();
        System.out.print("Введите email: ");
        String tempEmail = in.nextLine();

        readers.add(new Reader(tempName, tempEmail, new ArrayList<Book>()));
    }

    // library.findBooks(book -> book.getAuthor().equals("Толстой"));
    public Book findBook(Predicate<Book> condition) throws BookNotFoundException {
        return books.stream()
                .filter(condition)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Такой книги нет в библиотеке"));
    }

    public Reader findReader(Predicate<Reader> condition) throws ReaderNotFoundException {
        return readers.stream()
                .filter(condition)
                .findFirst()
                .orElseThrow(() -> new ReaderNotFoundException("Такого читателя нет в библиотеке"));
    }

    public List<Book> sortedForKey(SortKey sortKey) {
        return switch (sortKey) {
            case TITLE -> sortBooks(Comparator.comparing(Book::getTitle));
            case AUTHOR -> sortBooks(Comparator.comparing(Book::getAuthor));
            case YEAR -> sortBooks(Comparator.comparing(Book::getYearOfPublication));
            case GENRE -> sortBooks(Comparator.comparing(Book::getGenre));
        };

    }

    private List<Book> sortBooks(Comparator<Book> comparator) {
        return books.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public Set<String> setAllAuthor() {
        return books.stream()
                .map(Book::getAuthor)
                .collect(Collectors.toSet());
    }

    public void returnBookFromReader(Book book, Reader reader) throws BookNotFoundException {
        if (reader.сontainsBook(book)) {
            reader.removeBookForReader(book);
        }
        else {
            throw new BookNotFoundException("Такой книги нет у читателя");
        }
    }

    public void giveBookReader(Book book, Reader reader) throws BookIsMissingException {
        if (book.isFree()) {
            reader.addBookForReader(book);
        }
        else {
            throw new BookIsMissingException("Книга уже у другого читателя, дождитесь ее возврата");
        }
    }

    public Book mostPopularBooks() {
        return sortBooks(Comparator.comparing(Book::getCounter)).reversed()
                .stream()
                .findFirst()
                .orElse(null);
    }
}
