package ch.zhaw.it.pm2.taskhunter.mvc.models;

import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.PasswordEncryption;

/**
 * String criteria object to bundle user information.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserStringCriteria {
    private final String username;
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String email;
    private final String passwordHash;

    public UserStringCriteria(String username, String firstName, String lastName, String phone, String email, String password) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.passwordHash = PasswordEncryption.encryptPassword(password);
    }

    /*
    * The getter methods.
    * */
    public String getUsername() {
        return username;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}
