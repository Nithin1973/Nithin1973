package com.example.catalog.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbConnection {
  private static final String JDBC_URL = "jdbc:mysql://localhost:3306/student_catalog?useSSL=false&serverTimezone=UTC";
  private static final String JDBC_USER = "catalog_user";
  private static final String JDBC_PASSWORD = "catalog_password";

  private DbConnection() {
  }

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
  }
}
