package com.substring.database.dao;

import com.substring.database.entity.IssueBook;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class IssueBookDao {

    private JdbcTemplate jdbcTemplate;

    public IssueBookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int issueBook(IssueBook issueBook){

        String sql = "insert into issued_book values(?,?,?,?,?,?,?,?)";
       return jdbcTemplate.update(sql,
               issueBook.getBookId(),
               issueBook.getUserId(),
               issueBook.getIssueDate(),
               issueBook.getSubmitDate(),
               issueBook.getIssueForDay(),
               issueBook.getTotalAmmount(),
               issueBook.getPenalty(),
               issueBook.isReturned());
    }

}
