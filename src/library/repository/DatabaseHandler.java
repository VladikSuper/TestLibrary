package library.repository;

import library.db.DatabaseConnection;
import library.exception.BookIsMissingException;
import library.exception.BookNotFoundException;
import library.exception.ReaderNotFoundException;
import library.model.Book;
import library.model.Reader;
import library.model.nameColumnsBooks;
import library.model.nameColumnsReaders;

import java.sql.*;
import java.util.*;

public class DatabaseHandler {
    public void insertBook(String title, String author, int year_of_publication, String genre, boolean is_free) {
        String query = "INSERT INTO books (title, author, year_of_publication, genre, is_free) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, String.valueOf(year_of_publication));
            pstmt.setString(4, genre);
            pstmt.setBoolean(5, is_free);
            pstmt.executeUpdate();
            System.out.println("Книга добавлена успешно");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertReader(String name, String email) {
        String query = "INSERT INTO readers VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            System.out.println("Пользователь успешно добавлен");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public Reader findReader(nameColumnsReaders columnName, String findValue) throws ReaderNotFoundException {
        String temp;

        switch (columnName) {
            case nameColumnsReaders.NAME -> temp = "name";
            case nameColumnsReaders.EMAIL -> temp = "email";
            default -> temp = "id";
        }

        String query = "SELECT * FROM readers WHERE " + temp + "::text = ?";
        String query2 = "SELECT * FROM books WHERE reader_id = (SELECT id FROM readers WHERE " + temp + "::text = ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             PreparedStatement pstmt2 = conn.prepareStatement(query2);) {
            pstmt.setString(1, findValue);
            pstmt2.setString(1, findValue);
            try (ResultSet rs = pstmt.executeQuery();
                 ResultSet rs2 = pstmt2.executeQuery();) {
                if (rs.next()) {
                    return mapResultSetToReader(rs, rs2);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        throw new ReaderNotFoundException("Читатель с " + temp + " " + findValue + " не найдена");
    }

    public Book findBook(nameColumnsBooks columnName, String findValue) throws BookNotFoundException {
        String temp;

        switch (columnName) {
            case nameColumnsBooks.TITLE -> temp = "title";
            case nameColumnsBooks.AUTHOR -> temp = "author";
            case nameColumnsBooks.YEAR -> temp = "year_of_publication";
            case nameColumnsBooks.GENRE -> temp = "genre";
            default -> temp = "id";
        }

        String query = "SELECT * FROM books WHERE " + temp + "::text = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, findValue);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBook(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        throw new BookNotFoundException("Книга с " + temp + " " + findValue + " не найдена");
    }


    public List<Book> getAllBooksSorted(nameColumnsBooks columnName) {
        List<Book> books = new ArrayList<>();
        String temp;

        switch (columnName) {
            case nameColumnsBooks.TITLE -> temp = "title";
            case nameColumnsBooks.AUTHOR -> temp = "author";
            case nameColumnsBooks.YEAR -> temp = "year_of_publication";
            case nameColumnsBooks.GENRE -> temp = "genre";
            default -> temp = "id";
        }


        String query = "SELECT * FROM books ORDER BY " + temp + " DESC";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }


    public void giveBookReader(Book book, Reader reader) throws BookIsMissingException {
        String checkQuery = "SELECT is_free FROM books WHERE id = ?";
        String updateQuery = "UPDATE books SET reader_id = ?, is_free = false WHERE id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            try (PreparedStatement checkPstmt = conn.prepareStatement(checkQuery)) {
                checkPstmt.setInt(1, book.getId());
                ResultSet rs = checkPstmt.executeQuery();

                if (rs.next()) {
                    boolean isFree = rs.getBoolean("is_free");
                    if (isFree) {
                        try (PreparedStatement updatePstmt = conn.prepareStatement(updateQuery)) {
                            updatePstmt.setInt(1, reader.getId());
                            updatePstmt.setInt(2, book.getId());
                            int rowsUpdated = updatePstmt.executeUpdate();

                            if (rowsUpdated > 0) {
                                System.out.println("Книга успешно выдана читателю с ID " + reader);
                            }
                        }
                    } else {
                        System.out.println("Ошибка: Книга уже находится у другого читателя.");
                    }
                } else {
                    throw new BookIsMissingException("Ошибка: Книга с таким ID не найдена.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при выдаче книги: " + e.getMessage());
        }
    }

    public void returnBook(Book book) throws BookNotFoundException {
        String query = "UPDATE books SET reader_id = NULL, is_free = TRUE WHERE id = ? ";

        try(Connection conn = DatabaseConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query))
        {
            pstmt.setInt(1, book.getId());
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Книга с ID " + book.getId() + " успешно возвращена в библиотеку.");
            } else {
                throw new BookNotFoundException("Ошибка: Книга с таким ID не найдена.");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при возврате книги: " + e.getMessage());
        }
    }


    public Set<String> setAllAuthors() {
        Set<String> readers = new HashSet<>();

        String query = "SELECT DISTINCT author FROM books;";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                readers.add(mapResultSetToReader(rs).getName());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return readers;
    }


    public List<Reader> showAllReaders() {
        List<Reader> readers = new ArrayList<>();

        String query = "SELECT * FROM readers";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                readers.add(mapResultSetToReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return readers;
    }

    public List<Book> showAllBooks() {
        List<Book> books = new ArrayList<>();

        String query = "SELECT * from books";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }


    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        return new Book(rs.getInt("id"),rs.getString("title"), rs.getString("author"),
                rs.getInt("year_of_publication"), rs.getString("genre"), rs.getBoolean("is_free"));
    }

    private List<Book> mapResultSetToBookList(ResultSet rs) throws SQLException {
        List<Book> books = new ArrayList<>();
        while (rs.next()) {
            Book book = mapResultSetToBook(rs);
            books.add(book);
        }
        return books;
    }

    private Reader mapResultSetToReader(ResultSet rsReader, ResultSet rsBooks) throws SQLException {
        return new Reader(rsReader.getInt("id"), rsReader.getString("name"),
                rsReader.getString("email"), mapResultSetToBookList(rsBooks));
    }

    private Reader mapResultSetToReader(ResultSet rsReader) throws SQLException {
        return new Reader(rsReader.getInt("id"), rsReader.getString("name"),
                rsReader.getString("email"), null);
    }
}
