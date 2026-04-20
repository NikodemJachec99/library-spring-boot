package edu.bi.springdemo.controller;


import edu.bi.springdemo.dto.CreateBookDTO;
import edu.bi.springdemo.entity.Book;
import edu.bi.springdemo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping("/add")
    @ResponseStatus(code = HttpStatus.CREATED) //code 201
    public @ResponseBody Book addBook(@Valid @RequestBody CreateBookDTO createBookDTO) {
        return bookService.addBook(createBookDTO.toEntity());
    }

    @GetMapping("/getAll")
    public @ResponseBody Iterable<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

}
