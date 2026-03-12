package com.springboot_book.demo.dao;

import com.springboot_book.demo.domain.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper {

    /**
     * 添加图书
     */
    @Insert("insert into book(id,name,author,type,description,cover,isbn,publish,number) values(#{id},#{name},#{author},#{type},#{description},#{cover},#{isbn},#{publish},#{number})")
    boolean addBook(Book book);
    /**
     * 删除图书
     */
    @Delete("delete from book where id= #{id}")
    boolean deleteBookById(Integer id);
    /**
     * 修改图书
     */
    @Update("update book set name=#{name},author=#{author},type=#{type},description=#{description},cover=#{cover},isbn=#{isbn},publish=#{publish},number=#{number} where id=#{id}")
    boolean updateBook(Book book);
    /**
     * 根据id查询图书
     */
    @Select("select * from book where id=#{id}")
    Book getBookById(Integer id);
    /**
     * 查询所有图书
     */
    @Select("select * from book")
    List<Book> getAllBook();
    /**
     * 根据书名查询图书
     */
    @Select("select * from book where name like '%${name}%'")
    List<Book> getBookByName(String name);
    /**
     * 根据作者查询图书
     */
    @Select("select * from book where author like '%${author}%'")
    List<Book> getBookByAuthor(String author);
    /**
     * 根据类型查询图书
     */
    @Select("select * from book where type like '%${type}%'")
    List<Book> getBookByType(String type);
    /**
     * 根据ISBN查询图书
     */
    @Select("select * from book where isbn like '%${isbn}%'")
    Book getBookByIsbn(String isbn);




}
