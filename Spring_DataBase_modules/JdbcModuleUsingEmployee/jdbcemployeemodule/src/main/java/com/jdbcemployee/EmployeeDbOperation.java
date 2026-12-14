
package com.jdbcemployee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDbOperation {

    @Autowired
    JdbcTemplate jdbcTemplate;

    // Insert employee details
    public int insertVales(Employee emp) {

        String query = "INSERT INTO employee VALUES('"
                + emp.getEmpName() + "',"
                + emp.getEmpId() + ","
                + emp.getEmpSalary() + ")";

        return jdbcTemplate.update(query);
    }

    // Retrieve employee details
    public void getEmployeeDetails() {

        String query = "SELECT * FROM employee";

        jdbcTemplate.queryForList(query)
                .forEach(System.out::println);
    }
}
