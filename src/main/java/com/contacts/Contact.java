package com.contacts;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Contact {

    private final int    id;
    private final String name;
    private final String email;
    private final String phone;
    private final String createdAt;

    // Constructor used when saving (no id yet)
    public Contact(String name, String email, String phone) {
        this.id        = 0;
        this.name      = name;
        this.email     = email;
        this.phone     = phone;
        this.createdAt = "";
    }

    // Constructor used when loading from database
    public Contact(int id, String name, String email, String phone, LocalDateTime createdAt) {
        this.id        = id;
        this.name      = name;
        this.email     = email;
        this.phone     = phone;
        this.createdAt = createdAt.format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm"));
    }

    public int    getId()        { return id; }
    public String getName()      { return name; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }
    public String getCreatedAt() { return createdAt; }

    public String getInitials() {
        String[] parts = name.trim().split("\\s+");
        if (parts.length == 1)
            return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
        return ("" + parts[0].charAt(0) + parts[parts.length - 1].charAt(0)).toUpperCase();
    }
}