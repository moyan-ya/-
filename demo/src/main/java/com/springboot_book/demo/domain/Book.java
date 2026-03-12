package com.springboot_book.demo.domain;


public class Book {
    /**
     * id
     */
    private Integer id;

    /**
     * 名称
     */
    private String name;

    /**
     * 作者
     */
    private String author;

    /**
     * 类型
     */
    private String type;

    /**
     * 描述
     */
    private String description;

    /**
     * 封面
     */
    private String cover;

    /**
     * isbn
     */
    private String isbn;

    /**
     * 出版社
     */
    private String publish;

    /**
     * 数量
     */
    private Integer number;

    public Book() {
    }

    public Book(Integer id, String name, String author, String type, String description, String cover, String isbn, String publish, Integer number) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.type = type;
        this.description = description;
        this.cover = cover;
        this.isbn = isbn;
        this.publish = publish;
        this.number = number;
    }

    public Book(String name, String author, String type, String description, String cover, String isbn, String publish, Integer number) {
        this.name = name;
        this.author = author;
        this.type = type;
        this.description = description;
        this.cover = cover;
        this.isbn = isbn;
        this.publish = publish;
        this.number = number;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublish() {
        return publish;
    }

    public void setPublish(String publish) {
        this.publish = publish;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", cover='" + cover + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publish='" + publish + '\'' +
                ", number=" + number +
                '}';
    }
}