package com.contacts;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class ContactValidator {

    private static final Pattern EMAIL =
        Pattern.compile("^[\\w.+\\-]+@[\\w\\-]+(\\.[\\w\\-]+)+$");

    private static final Pattern PHONE =
        Pattern.compile("^[+]?[\\d][\\d\\s()\\-]{6,19}$");

    public Map<String, String> validate(String name, String email, String phone) {
        Map<String, String> errors = new HashMap<>();

        if (name == null || name.isBlank())
            errors.put("name", "Name is required.");
        else if (name.trim().length() < 2)
            errors.put("name", "Name must be at least 2 characters.");
        else if (name.trim().length() > 100)
            errors.put("name", "Name must be 100 characters or fewer.");

        if (email == null || email.isBlank())
            errors.put("email", "Email address is required.");
        else if (!EMAIL.matcher(email.trim()).matches())
            errors.put("email", "Please enter a valid email address.");

        if (phone == null || phone.isBlank())
            errors.put("phone", "Phone number is required.");
        else if (!PHONE.matcher(phone.trim()).matches())
            errors.put("phone", "Enter a valid phone number.");

        return errors;
    }
}