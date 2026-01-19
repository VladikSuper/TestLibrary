package library;

import library.exception.BookIsMissingException;
import library.exception.BookNotFoundException;
import library.exception.ReaderNotFoundException;
import library.model.Book;
import library.model.Reader;
import library.model.nameColumnsBooks;
import library.model.nameColumnsReaders;
import library.service.Library;

import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {

        System.out.println("=== Добро пожаловать в систему управления библиотекой ===\n");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1 -> addBook();
                    case 2 -> addReader();
                    case 3 -> searchBooks();
                    case 4 -> giveBookToReader();
                    case 5 -> returnBookFromReader();
                    case 6 -> sortBooks();
                    case 7 -> showAllAuthors();
                    case 8 -> showAllBooks();
                    case 9 -> showAllReaders();
                    case 0 -> {
                        System.out.println("Завершение работы программы...");
                        running = false;
                    }
                    default -> System.out.println("Неверный выбор. Попробуйте еще раз.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            if (running) {
                System.out.println("\nНажмите Enter для продолжения...");
                scanner.nextLine();
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Добавить книгу");
        System.out.println("2. Добавить читателя");
        System.out.println("3. Найти книгу");
        System.out.println("4. Выдать книгу читателю");
        System.out.println("5. Вернуть книгу от читателя");
        System.out.println("6. Сортировать книги");
        System.out.println("7. Показать всех авторов");
        System.out.println("8. Показать все книги в библиотеке");
        System.out.println("9. Показать всех читателей");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    private static void addBook() {
        System.out.println("\n=== Добавление книги ===");
        library.addBook();
        System.out.println("Книга успешно добавлена!");
    }

    private static void addReader() {
        System.out.println("\n=== Добавление читателя ===");
        library.addReader();
        System.out.println("Читатель успешно добавлен!");
    }

    private static void searchBooks() {
        System.out.println("\n=== Поиск книги ===");

        try {
            findBook().print();

        } catch (BookNotFoundException e) {
            System.out.println("Книга не найдена: " + e.getMessage());
        }
    }

    private static Book findBook() throws BookNotFoundException {
        System.out.println("Выберите критерий поиска:");
        System.out.println("1. По Названию");
        System.out.println("2. По автору");
        System.out.println("3. По году издания");
        System.out.println("4. По жанру");
        System.out.print("Ваш выбор: ");

        int searchChoice = scanner.nextInt();
        scanner.nextLine();

            nameColumnsBooks nameColumnBook = switch (searchChoice) {
                case 1 -> nameColumnsBooks.TITLE;
                case 2 -> nameColumnsBooks.AUTHOR;
                case 3 -> nameColumnsBooks.YEAR;
                case 4 -> nameColumnsBooks.GENRE;
                default -> {
                    System.out.println("Неверный выбор, значение установлено по названию.");
                    yield nameColumnsBooks.TITLE;
                }
            };

            System.out.println("Введите значение:");
            String findValue = scanner.nextLine();
            return library.findBook(nameColumnBook, findValue);
    }

    private static Reader findReader() throws ReaderNotFoundException {
        System.out.println("Выберите критерий поиска читателя:");
        System.out.println("1. По имени");
        System.out.println("2. По почте");
        System.out.print("Ваш выбор: ");

        int searchChoice = scanner.nextInt();
        scanner.nextLine();

        nameColumnsReaders nameColumnReader = switch (searchChoice) {
            case 1 -> nameColumnsReaders.NAME;
            case 2 -> nameColumnsReaders.EMAIL;
            default -> {
                System.out.println("Неверный выбор, значение установлено по имени.");
                yield nameColumnsReaders.NAME;
            }
        };

        System.out.println("Введите значение:");
        String findValue = scanner.nextLine();
        return library.findReader(nameColumnReader, findValue);
    }

    private static void giveBookToReader() {
        System.out.println("\n=== Выдача книги читателю ===");

        try {
            System.out.println("Найдена книга:");
            Book foundBook = findBook();
            foundBook.print();

            System.out.println("Найдена читатель:");
            Reader foundReader = findReader();
            foundReader.print();

            library.giveBookReader(foundBook, foundReader);

            System.out.println("Книга успешно выдана!");

        } catch (BookNotFoundException | ReaderNotFoundException | BookIsMissingException e) {
            System.out.println("Ошибка при поиске: " + e.getMessage());
        }
    }

    private static void returnBookFromReader() {
        System.out.println("\n=== Возврат книги от читателя ===");
            try {

            library.returnBook(findBook());

        } catch (BookNotFoundException e) {
            System.out.println("Ошибка при поиске: " + e.getMessage());
        }
    }

    private static void sortBooks() {
        System.out.println("\n=== Сортировка книг ===");
        System.out.println("Выберите критерий сортировки:");
        System.out.println("1. По названию");
        System.out.println("2. По автору");
        System.out.println("3. По году издания");
        System.out.println("4. По жанру");
        System.out.print("Ваш выбор: ");

        int sortChoice = scanner.nextInt();
        scanner.nextLine();

        nameColumnsBooks sortKey = switch (sortChoice) {
            case 1 -> nameColumnsBooks.TITLE;
            case 2 -> nameColumnsBooks.AUTHOR;
            case 3 -> nameColumnsBooks.YEAR;
            case 4 -> nameColumnsBooks.GENRE;
            default -> {
                System.out.println("Неверный выбор.");
                yield null;
            }
        };

        if (sortKey != null) {
            List<Book> sortedBooks = library.sortedForKey(sortKey);
            System.out.println("Отсортированные книги:");
            for (Book book : sortedBooks) {
                System.out.println("- " + book.getTitle() + " (" + book.getAuthor() + ", " + book.getYearOfPublication() + ")");
            }
        }
    }

    private static void showAllAuthors() {
        System.out.println("\n=== Все авторы ===");
        Set<String> authors = library.setAllAuthor();
        for (String author : authors) {
            System.out.println("- " + author);
        }
    }

    private static void showAllBooks() {
        List<Book> books = library.showAllBooks();
        System.out.println("\n=== Все книги в библиотеке ===");
        if (books.isEmpty()) {
            System.out.println("В библиотеке нет книг.");
        } else {
            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                System.out.print((i + 1) + ". ");
                book.printBookInLine();
            }
        }
    }

    private static void showAllReaders() {
        List<Reader> readers = library.showAllReader();
        System.out.println("\n=== Все читатели ===");
        if (readers.isEmpty()) {
            System.out.println("В библиотеке нет читателей.");
        } else {
            for (int i = 0; i < readers.size(); i++) {
                Reader reader = readers.get(i);
                System.out.println((i + 1) + ". " + reader.getName() + " (" + reader.getEmail() + ") - книг: " + reader.getListBooks().size());
            }
        }
    }
}
