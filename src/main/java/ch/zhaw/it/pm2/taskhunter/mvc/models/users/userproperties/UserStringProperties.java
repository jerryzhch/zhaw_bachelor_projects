package ch.zhaw.it.pm2.taskhunter.mvc.models.users.userproperties;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias.UserStringCriteria;
import javafx.beans.property.SimpleStringProperty;

/**
 * UserStringProperties to bundle all the SimpleStringProperty parameters of the user.
 *
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserStringProperties {
    private final SimpleStringProperty username;
    private final SimpleStringProperty firstName;
    private final SimpleStringProperty lastName;
    private final SimpleStringProperty phone;
    private final SimpleStringProperty email;
    private final SimpleStringProperty passwordHash;
    private final SimpleStringProperty organization;
    private final SimpleStringProperty role;


    public UserStringProperties(SimpleStringProperty username, SimpleStringProperty firstName, SimpleStringProperty lastName, SimpleStringProperty phone, SimpleStringProperty email, SimpleStringProperty passwordHash, SimpleStringProperty organization, SimpleStringProperty role) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.passwordHash = passwordHash;
        this.organization = organization;
        this.role = role;
    }

    public UserStringProperties(UserStringCriteria userStringCriteria) {
        this.username = new SimpleStringProperty(userStringCriteria.getUsername());
        this.firstName = new SimpleStringProperty(userStringCriteria.getFirstName());
        this.lastName = new SimpleStringProperty(userStringCriteria.getLastName());
        this.phone = new SimpleStringProperty(userStringCriteria.getPhone());
        this.email = new SimpleStringProperty(userStringCriteria.getEmail());
        this.passwordHash = new SimpleStringProperty(userStringCriteria.getPasswordHash());
        this.organization = new SimpleStringProperty(userStringCriteria.getOrganization());
        this.role = new SimpleStringProperty(userStringCriteria.getRole());
    }

    /*
     * The getter methods.
     * */

    public String getUsername() {
        return username.get();
    }

    public String getFirstName() {
        return firstName.get();
    }

    public String getLastName() {
        return lastName.get();
    }

    public String getPhone() {
        return phone.get();
    }

    public String getEmail() {
        return email.get();
    }

    public String getPasswordHash() {
        return passwordHash.get();
    }

    public String getOrganization() {
        return organization.get();
    }

    public String getRole() {
        return role.get();
    }

    /*
     * The properties.
     * */
    public SimpleStringProperty lastNameProperty() {
        return lastName;
    }

    public SimpleStringProperty usernameProperty() {
        return username;
    }

    public SimpleStringProperty firstNameProperty() {
        return firstName;
    }

    public SimpleStringProperty phoneProperty() {
        return phone;
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public SimpleStringProperty passwordHashProperty() {
        return passwordHash;
    }

    public SimpleStringProperty organizationProperty() {
        return organization;
    }

    public SimpleStringProperty roleProperty() {
        return role;
    }


    /*
     * The setter methods.
     * */
    public void setUsername(String username) {
        this.username.set(username);
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash.set(passwordHash);
    }

    public void setOrganization(String organization) {
        this.organization.set(organization);
    }

    public void setRole(String role) {
        this.role.set(role);
    }
}
