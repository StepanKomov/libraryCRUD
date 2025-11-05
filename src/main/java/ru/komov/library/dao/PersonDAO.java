package ru.komov.library.dao;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.komov.library.model.Book;
import ru.komov.library.model.Person;

import java.util.List;
import java.util.Objects;

@Component
public class PersonDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PersonDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Person> index(){
        return jdbcTemplate.query("SELECT * FROM PERSON",
                new BeanPropertyRowMapper<>(Person.class));
    }
    public Person show(int person_id){
        return jdbcTemplate.query("SELECT * FROM PERSON WHERE person_id=?", new Object[]{person_id},
        new BeanPropertyRowMapper<>(Person.class)).stream().findAny().orElse(null);
    }
    public void save(Person person){
        jdbcTemplate.update("INSERT INTO Person(full_name, age) values  (?, ?)",
                person.getFull_name(), person.getAge());
    }
    public void update(int id, Person updatedPerson){
        jdbcTemplate.update("UPDATE  Person SET full_name = ?, age = ? where person_id=?",
                updatedPerson.getFull_name(), updatedPerson.getAge(), id);
    }
    public void delete(int id){
        jdbcTemplate.update("DELETE FROM PRSON where id = ?", id);
    }
    public List<Book> getBookByPersonId(int person_id){
        return jdbcTemplate.query("SELECT * FROM Book WHERE person_id = ?", new Object[]{person_id},
                new BeanPropertyRowMapper<>(Book.class));
    }

}
