package ru.komov.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.komov.library.model.Book;
import ru.komov.library.model.Person;

import java.util.List;
import java.util.Optional;

@Component
public class BookDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BookDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<Book> index() {
        return jdbcTemplate.query("SELECT * FROM Book", new BeanPropertyRowMapper<>(Book.class));

    }
    public Book show(int book_id){
        return jdbcTemplate.query("SELECT * FROM Book WHERE book_id=?", new Object[]{book_id}, new BeanPropertyRowMapper<>(Book.class))
                .stream().findAny().orElse(null);
    }
    public void save(Book book){
        jdbcTemplate.update("INSERT INTO Book(title, avtor, year_book) VALUES (?,?,?)",
                book.getTitle(), book.getAvtor(), book.getYear_book());
    }
    public void update(int book_id, Book updateBook){
        jdbcTemplate.update("UPDATE Book SET title=?, avtor=?, year_book=? WHERE book_id=?",
                updateBook.getTitle(), updateBook.getAvtor(), updateBook.getYear_book(), book_id);
    }
    public void delete(int book_id){
        jdbcTemplate.update("DELETE FROM Book WHERE book_id=?",
                book_id);
    }
    public void assignBook(int book_id, Person selectedPerson){
        jdbcTemplate.update("UPDATE Book SET person_id=? where book_id = ?",
                selectedPerson.getPerson_id(), book_id);
    }
    public void returnBook(int book_id){
        jdbcTemplate.update("UPDATE Book SET person_id = null where book_id = ?", book_id);
    }
    public Optional<Person> getBookOwner(int book_id) {
        // Выбираем все колонки таблицы Person из объединенной таблицы
        return jdbcTemplate.query("SELECT Person.* FROM Book JOIN Person ON Book.person_id = Person.person_id" +
                        " WHERE Book.book_id = ?", new Object[]{book_id}, new BeanPropertyRowMapper<>(Person.class))
                .stream().findAny();
    }
}

