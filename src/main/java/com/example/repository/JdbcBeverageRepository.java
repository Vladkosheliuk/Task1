package com.example.repository;

import javax.sql.DataSource;

public class JdbcBeverageRepository implements BeverageRepository {

    private final DataSource dataSource;

    public JdbcBeverageRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public String findAll() {
        return "Data from JDBC repository";
    }
}