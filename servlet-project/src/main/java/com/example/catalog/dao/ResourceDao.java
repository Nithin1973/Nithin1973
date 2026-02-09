package com.example.catalog.dao;

import com.example.catalog.model.Resource;
import com.example.catalog.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ResourceDao {
  public List<Resource> findAll() throws SQLException {
    String sql = "SELECT id, title, description, resource_type, resource_url, created_by, created_at, updated_at FROM resources ORDER BY created_at DESC";
    List<Resource> results = new ArrayList<>();

    try (Connection connection = DbConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        results.add(mapRow(resultSet));
      }
    }

    return results;
  }

  public Resource findById(long id) throws SQLException {
    String sql = "SELECT id, title, description, resource_type, resource_url, created_by, created_at, updated_at FROM resources WHERE id = ?";

    try (Connection connection = DbConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);
      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapRow(resultSet);
        }
      }
    }

    return null;
  }

  public long create(Resource resource) throws SQLException {
    String sql = "INSERT INTO resources (title, description, resource_type, resource_url, created_by, updated_at) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection connection = DbConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      statement.setString(1, resource.getTitle());
      statement.setString(2, resource.getDescription());
      statement.setString(3, resource.getResourceType());
      statement.setString(4, resource.getResourceUrl());
      statement.setLong(5, resource.getCreatedBy());
      statement.setObject(6, resource.getUpdatedAt());
      statement.executeUpdate();

      try (ResultSet keys = statement.getGeneratedKeys()) {
        if (keys.next()) {
          return keys.getLong(1);
        }
      }
    }

    return 0;
  }

  public void update(Resource resource) throws SQLException {
    String sql = "UPDATE resources SET title = ?, description = ?, resource_type = ?, resource_url = ?, updated_at = ? WHERE id = ?";

    try (Connection connection = DbConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, resource.getTitle());
      statement.setString(2, resource.getDescription());
      statement.setString(3, resource.getResourceType());
      statement.setString(4, resource.getResourceUrl());
      statement.setObject(5, resource.getUpdatedAt());
      statement.setLong(6, resource.getId());
      statement.executeUpdate();
    }
  }

  public void delete(long id) throws SQLException {
    String sql = "DELETE FROM resources WHERE id = ?";

    try (Connection connection = DbConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);
      statement.executeUpdate();
    }
  }

  private Resource mapRow(ResultSet resultSet) throws SQLException {
    Resource resource = new Resource();
    resource.setId(resultSet.getLong("id"));
    resource.setTitle(resultSet.getString("title"));
    resource.setDescription(resultSet.getString("description"));
    resource.setResourceType(resultSet.getString("resource_type"));
    resource.setResourceUrl(resultSet.getString("resource_url"));
    resource.setCreatedBy(resultSet.getLong("created_by"));
    if (resultSet.getTimestamp("created_at") != null) {
      resource.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
    }
    if (resultSet.getTimestamp("updated_at") != null) {
      resource.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
    }
    return resource;
  }
}
