package com.springboot_book.demo.service.impl;

import com.springboot_book.demo.dao.BookMapper;
import com.springboot_book.demo.domain.Book;
import com.springboot_book.demo.domain.Code;
import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceimpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    /**
     * Description: 根据作者查询
     */
    @Override
    public Result getBookByAuthor(String author) {
        List<Book> books = bookMapper.getBookByAuthor(author);
        if (books != null){
            return new Result(Code.GET_SUCCESS, books, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "没有该作者相关书籍");
        }
    }

    /**
     * Description: 根据类型查询
     */
    @Override
    public Result getBookByType(String type) {
        List<Book> books = bookMapper.getBookByType(type);
        if (books != null){
            return new Result(Code.GET_SUCCESS, books, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "类型错误");
        }
    }

    /**
     * Description: 根据书名查询
     */
    @Override
    public Result getBookByName(String name) {
        List<Book> books = bookMapper.getBookByName(name);
        if (books != null){
            return new Result(Code.GET_SUCCESS, books, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "没有该书");
        }
    }

    /**
     * Description: 查询所有
     */
    @Override
    public Result getAllBook() {
        List<Book> books = bookMapper.getAllBook();
        if (books != null){
            return new Result(Code.GET_SUCCESS, books, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "没有书籍");
        }
    }

    /**
     * Description: 根据id查询
     */
    @Override
    public Result getBookById(Integer id) {
        Book book = bookMapper.getBookById(id);
        if (book != null){
            return new Result(Code.GET_SUCCESS, book, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "查询错误");
        }
    }

    /**
     * Description: 根据isbn查询
     */
    @Override
    public Result getBookByIsbn(String isbn) {
        Book book = bookMapper.getBookByIsbn(isbn);
        if (book != null){
            return new Result(Code.GET_SUCCESS, book, "查询成功");
        }else {
            return new Result(Code.GET_ERROR, null, "没有该书");
        }
    }
    /**
     * Description: 添加书籍
     */
    @Override
    public Result addBook(Book book) {//可能会添加已有图书，ISBN一样
        try {
            Book book1 = bookMapper.getBookByIsbn(book.getIsbn());
            if (book1 != null && book1.getName().equals(book.getName())){
                book1.setNumber(book1.getNumber()+book.getNumber());
                bookMapper.updateBook(book1);
                return new Result(Code.ADD_SUCCESS, null, "已存在该书,添加数量成功");
            }else if (book1 != null && !book1.getName().equals(book.getName())) {
                return new Result(Code.ADD_ERROR, null, "添加错误");
            }else {
                boolean flag = bookMapper.addBook(book);
                if (flag){
                    return new Result(Code.ADD_SUCCESS, null, "添加成功");
                }else {
                    return new Result(Code.ADD_ERROR, null, "添加失败");
                }
            }
        } catch (Exception e) {
            return new Result(Code.ADD_ERROR, null, "添加失败");
        }
    }

    /**
     * Description: 修改书籍信息
     */
    @Override
    public Result updateBook(Book book) {
        try {
            boolean flag = bookMapper.updateBook(book);
            if (flag){
                return new Result(Code.PUT_SUCCESS, null, "修改成功");
            }else {
                return new Result(Code.PUT_ERROR, null, "修改失败");
            }
        } catch (Exception e) {
            return new Result(Code.PUT_ERROR, null, "修改失败");
        }
    }

    /**
     * Description: 删除书籍
     */
    @Override
    public Result deleteBookById(Integer id) {
        boolean flag = bookMapper.deleteBookById(id);
        if (flag){
            return new Result(Code.DEL_SUCCESS, null, "删除成功");
        }else {
            return new Result(Code.DEL_ERROR, null, "删除失败");
        }
    }
}
