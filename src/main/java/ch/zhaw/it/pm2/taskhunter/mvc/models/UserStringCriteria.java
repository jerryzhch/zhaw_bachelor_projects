package ch.zhaw.it.pm2.taskhunter.mvc.models;

public class UserStringCriterias {
    private final String username;
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String email;

    public UserStringCriterias(String username, String firstName, String lastName, String phone, String email) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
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
}
