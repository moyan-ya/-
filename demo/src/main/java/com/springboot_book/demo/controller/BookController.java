package com.springboot_book.demo.controller;

import com.springboot_book.demo.domain.Book;
import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/book")
//@CrossOrigin
public class BookController {
    @Autowired
    private BookService bookService;


    @GetMapping("/getBookById/{id}")
    public Result getBookById(@PathVariable("id") Integer id){
        return bookService.getBookById(id);
    }
    @GetMapping("/getBookByIsbn/{isbn}")
    public Result getBookByIsbn(@PathVariable("isbn") String isbn){
        return bookService.getBookByIsbn(isbn);
    }
    @GetMapping("/getAllBook")
    public Result getAllBook(){
        return bookService.getAllBook();
    }
    @GetMapping("/getBookByName/{name}")
    public Result getBookByName(@PathVariable("name") String name){
        return bookService.getBookByName(name);
    }
    @GetMapping("/getBookByType/{type}")
    public Result getBookByType(@PathVariable("type") String type){
        return bookService.getBookByType(type);
    }
    @GetMapping("/getBookByAuthor/{author}")
    public Result getBookByAuthor(@PathVariable("author") String author){
        return bookService.getBookByAuthor(author);
    }
    @PostMapping("/addBook")
    public Result addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }
    @PutMapping("/updateBook")
    public Result updateBook(@RequestBody Book book){
        return bookService.updateBook(book);
    }
    @DeleteMapping("/deleteBookById/{id}")
    public Result deleteBookById(@PathVariable("id") Integer id){
        return bookService.deleteBookById(id);
    }

}
