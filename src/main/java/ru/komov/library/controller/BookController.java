package ru.komov.library.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.komov.library.dao.BookDAO;
import ru.komov.library.dao.PersonDAO;
import ru.komov.library.model.Book;
import ru.komov.library.model.Person;

import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookDAO bookDAO;
    private final PersonDAO personDAO;


    @Autowired
    public BookController(BookDAO bookDAO, PersonDAO personDAO) {
        this.bookDAO = bookDAO;
        this.personDAO = personDAO;
    }

    @GetMapping()
    public String index(Model model){
        model.addAttribute("books", bookDAO.index());
        return "books/index";
    }
    @GetMapping("/{id}")
    public String show(@PathVariable("id") int book_id, Model model,
                       @ModelAttribute("person") Person person){
        model.addAttribute("book", bookDAO.show(book_id));

        Optional<Person> bookOwner = bookDAO.getBookOwner(book_id);

        if (bookOwner.isPresent())
            model.addAttribute("owner", bookOwner.get());
        else
            model.addAttribute("people", personDAO.index());

        return "books/show";
    }
    @GetMapping("/new")
    public String newBook(@ModelAttribute("book") Book book){
        return "books/new";
    }
    @PostMapping()
    public String create(@ModelAttribute("book") @Valid Book book,
                         BindingResult bindingResult){

        if (bindingResult.hasErrors())
            return "books/new";
        bookDAO.save(book);
        return "redirect:/books";
    }
    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id){
        model.addAttribute("book", bookDAO.show(id));
        return "books/edit";
    }
    @PatchMapping("/{id}")
    public String update(@ModelAttribute("book") @Valid Book book,BindingResult bindingResult,
                         @PathVariable("id") int book_id){
        if (bindingResult.hasErrors())
            return "people/edit";
        bookDAO.update(book_id, book);
        return "redirect:/books";
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int book_id){
        bookDAO.delete(book_id);
        return "redirect:/books";
    }
    @PostMapping("/{id}/assign")
    public String assign(@PathVariable("id") int book_id,
                         @ModelAttribute("person") Person selectedPerson){
        bookDAO.assignBook(book_id, selectedPerson);
        return "redirect:/books/" + book_id;
    }
    @PostMapping("/{id}/return")
    public String returnBook(@PathVariable("id") int book_id){
        bookDAO.returnBook(book_id);
        return "redirect:/books/" + book_id;
    }

}
