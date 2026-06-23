package com.contacts;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAOImpl implements ContactDAO {

    private final DataSource dataSource;

    public ContactDAOImpl() {
        this.dataSource = DBUtil.getDataSource();
    }

    @Override
    public void addContact(Contact contact) throws SQLException {
        String sql = "INSERT INTO contacts (name, email, phone) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contact.getName());
            stmt.setString(2, contact.getEmail());
            stmt.setString(3, contact.getPhone());
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Contact> getAllContacts() throws SQLException {
        String sql = "SELECT * FROM contacts ORDER BY created_at DESC";
        List<Contact> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public List<Contact> searchContacts(String keyword) throws SQLException {
        String sql = """
            SELECT * FROM contacts
            WHERE LOWER(name)  LIKE LOWER(CONCAT('%', ?, '%'))
               OR LOWER(email) LIKE LOWER(CONCAT('%', ?, '%'))
            ORDER BY created_at DESC
            """;
        List<Contact> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, keyword);
            stmt.setString(2, keyword);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    private Contact mapRow(ResultSet rs) throws SQLException {
        return new Contact(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getTimestamp("created_at").toLocalDateTime()
        );
    }
}