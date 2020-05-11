package ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias;

import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.PasswordEncryption;

/**
 * String criteria object to bundle user information.
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class UserStringCriteria {
    private final String username;
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String email;
    private final String passwordHash;
    private final String organization;
    private final String role;

    public UserStringCriteria(String username, String firstName, String lastName, String phone, String email, String password, String organization, String role) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.passwordHash = PasswordEncryption.encryptPassword(password);
        this.organization = organization;
        this.role = role;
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

    public String getOrganization() {
        return organization;
    }

    public String getRole() {
        return role;
    }
}
