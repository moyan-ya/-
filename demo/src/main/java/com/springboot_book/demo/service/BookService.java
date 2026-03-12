package com.springboot_book.demo.service;

import com.springboot_book.demo.domain.Book;
import com.springboot_book.demo.domain.Result;

public interface BookService {
    /**
     * 根据作者查询书籍
     */
    Result getBookByAuthor(String author);
    /**
     * 根据类型查询书籍
     */
    Result getBookByType(String type);
    /**
     * 根据书名查询书籍
     */
    Result getBookByName(String name);
    /**
     * 查询所有书籍
     */
    Result getAllBook();
    /**
     * 根据id查询书籍
     */
    Result getBookById(Integer id);
    /**
     * 根据isbn查询书籍
     */
    Result getBookByIsbn(String isbn);
    /**
     * 添加书籍
     */
    Result addBook(Book book);
    /**
     * 修改书籍
     */
    Result updateBook(Book book);
    /**
     * 删除书籍
     */
    Result deleteBookById(Integer id);
}
