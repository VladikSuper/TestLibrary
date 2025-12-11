import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library;

    public static void main(String[] args) {
        // Создаем библиотеку с начальными данными
        initializeLibrary();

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
                    case 3 -> searchBook();
                    case 4 -> giveBookToReader();
                    case 5 -> returnBookFromReaderDemo();
                    case 6 -> sortBooks();
                    case 7 -> showAllAuthors();
                    case 8 -> showMostPopularBook();
                    case 9 -> showAllBooks();
                    case 10 -> showAllReaders();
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

    private static void initializeLibrary() {
        List<Book> initialBooks = Arrays.asList(
                new Book("Война и мир", "Толстой Л.Н.", 1869, "Роман"),
                new Book("Преступление и наказание", "Достоевский Ф.М.", 1866, "Роман"),
                new Book("Мастер и Маргарита", "Булгаков М.А.", 1967, "Фантастика"),
                new Book("Евгений Онегин", "Пушкин А.С.", 1833, "Роман в стихах")
        );

        List<Reader> initialReaders = Arrays.asList(
                new Reader("Иванов И.И.", "ivanov@email.com", new ArrayList<>()),
                new Reader("Петров П.П.", "petrov@email.com", new ArrayList<>())
        );

        library = new Library(new ArrayList<>(initialBooks), new ArrayList<>(initialReaders));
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
        System.out.println("8. Показать самую популярную книгу");
        System.out.println("9. Показать все книги в библиотеке");
        System.out.println("10. Показать всех читателей");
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

    private static void searchBook() {
        System.out.println("\n=== Поиск книги ===");
        System.out.println("Выберите критерий поиска:");
        System.out.println("1. По автору");
        System.out.println("2. По названию");
        System.out.println("3. По жанру");
        System.out.println("4. По году издания");
        System.out.print("Ваш выбор: ");

        int searchChoice = scanner.nextInt();
        scanner.nextLine();

        try {
            Book foundBook = null;
            switch (searchChoice) {
                case 1 -> {
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getAuthor().contains(author));
                }
                case 2 -> {
                    System.out.print("Введите название: ");
                    String title = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getTitle().contains(title));
                }
                case 3 -> {
                    System.out.print("Введите жанр: ");
                    String genre = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getGenre().contains(genre));
                }
                case 4 -> {
                    System.out.print("Введите год издания: ");
                    int year = scanner.nextInt();
                    foundBook = library.findBook(book -> book.getYearOfPublication() == year);
                }
                default -> {
                    System.out.println("Неверный выбор критерия поиска.");
                    return;
                }
            }

            System.out.println("Найдена книга:");
            foundBook.print();

        } catch (BookNotFoundException e) {
            System.out.println("Книга не найдена: " + e.getMessage());
        }
    }

    private static void giveBookToReader() {
        System.out.println("\n=== Выдача книги читателю ===");
        System.out.println("Выберите критерий поиска книги:");
        System.out.println("1. По автору");
        System.out.println("2. По названию");
        System.out.println("3. По жанру");
        System.out.println("4. По году издания");
        System.out.print("Ваш выбор: ");

        int searchChoice = scanner.nextInt();
        scanner.nextLine();

        try {
            Book foundBook = null;
            switch (searchChoice) {
                case 1 -> {
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getAuthor().contains(author));
                }
                case 2 -> {
                    System.out.print("Введите название: ");
                    String title = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getTitle().contains(title));
                }
                case 3 -> {
                    System.out.print("Введите жанр: ");
                    String genre = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getGenre().contains(genre));
                }
                case 4 -> {
                    System.out.print("Введите год издания: ");
                    int year = scanner.nextInt();
                    foundBook = library.findBook(book -> book.getYearOfPublication() == year);
                }
                default -> {
                    System.out.println("Неверный выбор критерия поиска.");
                    return;
                }
            }

            System.out.println("Найдена книга:");
            foundBook.print();

            System.out.println("Выберите критерий поиска читателя:");
            System.out.println("1. По имени");
            System.out.println("2. По почте");
            System.out.print("Ваш выбор: ");

            searchChoice = scanner.nextInt();
            scanner.nextLine();

            Reader foundReader = null;
            switch (searchChoice) {
                case 1 -> {
                    System.out.print("Введите имя: ");
                    String name = scanner.nextLine();
                    foundReader = library.findReader(reader -> reader.getName().contains(name));
                }
                case 2 -> {
                    System.out.print("Введите email: ");
                    String email = scanner.nextLine();
                    foundReader = library.findReader(reader -> reader.getEmail().contains(email));
                }
                default -> {
                    System.out.println("Неверный выбор критерия поиска.");
                    return;
                }
            }

            System.out.println("Найдена читатель:");
            foundReader.print();

            library.giveBookReader(foundBook, foundReader);

            System.out.println("Книга успешно выдана!");

        } catch (BookNotFoundException | ReaderNotFoundException | BookIsMissingException e) {
            System.out.println("Ошибка при поиске: " + e.getMessage());
        }
    }

    private static void returnBookFromReaderDemo() {
        System.out.println("\n=== Возврат книги от читателя ===");
        System.out.println("Выберите критерий поиска читателя:");
        System.out.println("1. По имени");
        System.out.println("2. По почте");
        System.out.print("Ваш выбор: ");

        int searchChoice = scanner.nextInt();
        scanner.nextLine();

        try {
            Reader foundReader = null;
            switch (searchChoice) {
                case 1 -> {
                    System.out.print("Введите имя: ");
                    String name = scanner.nextLine();
                    foundReader = library.findReader(reader -> reader.getName().contains(name));
                }
                case 2 -> {
                    System.out.print("Введите email: ");
                    String email = scanner.nextLine();
                    foundReader = library.findReader(reader -> reader.getEmail().contains(email));
                }
                default -> {
                    System.out.println("Неверный выбор критерия поиска.");
                    return;
                }
            }

            System.out.println("Найдена читатель:");
            foundReader.print();

            System.out.println("Выберите критерий поиска книги:");
            System.out.println("1. По автору");
            System.out.println("2. По названию");
            System.out.println("3. По жанру");
            System.out.println("4. По году издания");
            System.out.print("Ваш выбор: ");

            searchChoice = scanner.nextInt();
            scanner.nextLine();

            Book foundBook = null;
            switch (searchChoice) {
                case 1 -> {
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getAuthor().contains(author));
                }
                case 2 -> {
                    System.out.print("Введите название: ");
                    String title = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getTitle().contains(title));
                }
                case 3 -> {
                    System.out.print("Введите жанр: ");
                    String genre = scanner.nextLine();
                    foundBook = library.findBook(book -> book.getGenre().contains(genre));
                }
                case 4 -> {
                    System.out.print("Введите год издания: ");
                    int year = scanner.nextInt();
                    foundBook = library.findBook(book -> book.getYearOfPublication() == year);
                }
                default -> {
                    System.out.println("Неверный выбор критерия поиска.");
                    return;
                }
            }

            library.returnBookFromReader(foundBook, foundReader);

        } catch (BookNotFoundException | ReaderNotFoundException e) {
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

        SortKey sortKey = switch (sortChoice) {
            case 1 -> SortKey.TITLE;
            case 2 -> SortKey.AUTHOR;
            case 3 -> SortKey.YEAR;
            case 4 -> SortKey.GENRE;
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

    private static void showMostPopularBook() {
        System.out.println("\n=== Самая популярная книга ===");
        Book popularBook = library.mostPopularBooks();
        if (popularBook != null) {
            System.out.println("Самая популярная книга:");
            popularBook.print();
            System.out.println("Количество выдач: " + popularBook.getCounter());
        } else {
            System.out.println("Нет данных о популярности книг.");
        }
    }

    private static void showAllBooks() {
        System.out.println("\n=== Все книги в библиотеке ===");
        if (library.books.isEmpty()) {
            System.out.println("В библиотеке нет книг.");
        } else {
            for (int i = 0; i < library.books.size(); i++) {
                Book book = library.books.get(i);
                System.out.print((i + 1) + ". ");
                book.printBookInLine();
            }
        }
    }

    private static void showAllReaders() {
        System.out.println("\n=== Все читатели ===");
        if (library.readers.isEmpty()) {
            System.out.println("В библиотеке нет читателей.");
        } else {
            for (int i = 0; i < library.readers.size(); i++) {
                Reader reader = library.readers.get(i);
                System.out.println((i + 1) + ". " + reader.getName() + " (" + reader.getEmail() + ") - книг: " + reader.getListBooks().size());
            }
        }
    }
}
