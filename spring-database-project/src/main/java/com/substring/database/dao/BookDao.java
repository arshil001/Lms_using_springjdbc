package com.substring.database.dao;

import com.substring.database.entity.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.springframework.data.relational.core.query.Query.query;


@Repository
public class BookDao {

    private JdbcTemplate jdbcTemplate;

    public BookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public Book save(Book book)
    {
        String sql = "insert into book(title,about,author,language,available) values(?,?,?,?,?)";
        int rowsAffacted= jdbcTemplate.update(sql,
                book.getTitle(),
                book.getAbout(),
                book.getAuthor(),
                book.getLanguage(),
                book.isAvailable()
        );
       // System.out.println("Book added "+rowsAffacted);

        return book;
    }

    public void delete(int id)
    {
        String sql = "delete from book where id =?";
       int rowsAffacted= jdbcTemplate.update(sql,id);

        System.out.println("successfully deleted"+rowsAffacted);
    }

    public void update(int bookId, Book newbook)
    {
        String sql = "update book set title=?,author =?,about=?,language=?,available=?,price_for_day=? where id=? ";
        jdbcTemplate.update(sql,
                newbook.getTitle(),
                newbook.getAuthor(),
                newbook.getAbout(),
                newbook.getLanguage(),
                newbook.isAvailable(),
                newbook.getPriceOfDay(),
                bookId);
    }


    public Book get(int bookId) {

        String query = "select * from book where id = ?";

        Book book =  jdbcTemplate.queryForObject(query,new BookRowMapper(),bookId);

        return book;


    }

    public List<Book> getAll()
    {
        String sql = "select * from book";

        List<Book> books=jdbcTemplate.query(sql,new BookRowMapper());

        return books;


    }

    public List<Book> search(String titlekeyword)
    {
        String sql = "select * from book where title like ?";

       List<Book> books=jdbcTemplate.query(sql,new BookRowMapper(), "%"+titlekeyword+"%");

       return books;
    }
}
