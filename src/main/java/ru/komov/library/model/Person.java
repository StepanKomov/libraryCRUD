package ru.komov.library.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Person {
    private int person_id;
    @NotEmpty(message = "Name should not be empty")
    @Size(min = 3, max = 80, message = "Name should be between 2 and 80 characters")
    private String full_name;

    @Min(value = 0, message = "age should be greater then 0")
    private int age;

    public Person(String full_name, int person_id, int age) {
        this.full_name = full_name;
        this.person_id = person_id;
        this.age = age;
    }

    public Person() {
    }

    public int getPerson_id() {
        return person_id;
    }

    public void setPerson_id(int person_id) {
        this.person_id = person_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
