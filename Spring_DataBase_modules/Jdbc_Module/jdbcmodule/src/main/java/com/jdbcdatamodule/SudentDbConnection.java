
package com.jdbcdatamodule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class SudentDbConnection {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public int addStudent(Student student) {

        String query = "INSERT INTO student value('Rahul', 14, 22)";

        return jdbcTemplate.update(query);
    }
}
