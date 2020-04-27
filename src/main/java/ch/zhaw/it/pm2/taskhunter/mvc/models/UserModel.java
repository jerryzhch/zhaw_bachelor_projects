package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * Author: Luca Tirabassi (tirabluc)
 * UserModel class represents the User from the backend.
 */
public class UserModel {
    private SimpleObjectProperty<BigDecimal> userId;
    private SimpleStringProperty username;
    private SimpleStringProperty firstName;
    private SimpleStringProperty lastName;
    private SimpleStringProperty phone;
    private SimpleStringProperty email;
    private SimpleListProperty<PrivilegeModel> privileges;
    private SimpleObjectProperty<WalletModel> wallet;


    public UserModel(SimpleObjectProperty<BigDecimal> userId, SimpleStringProperty username, SimpleStringProperty firstName, SimpleStringProperty lastName, SimpleStringProperty phone, SimpleStringProperty email, SimpleListProperty<PrivilegeModel> privileges, SimpleObjectProperty<WalletModel> wallet) {
        this.userId = userId;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.privileges = privileges;
        this.wallet = wallet;
    }

    public BigDecimal getUserId() {
        return userId.get();
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userId;
    }

    public String getUsername() {
        return username.get();
    }

    public SimpleStringProperty usernameProperty() {
        return username;
    }

    public void setUsername(String username) {
        this.username.set(username);
    }

    public String getFirstName() {
        return firstName.get();
    }

    public SimpleStringProperty firstNameProperty() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public String getLastName() {
        return lastName.get();
    }

    public SimpleStringProperty lastNameProperty() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public String getPhone() {
        return phone.get();
    }

    public SimpleStringProperty phoneProperty() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public String getEmail() {
        return email.get();
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public ObservableList<PrivilegeModel> getPrivileges() {
        return privileges.get();
    }

    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return privileges;
    }

    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.privileges.set(privileges);
    }

    public WalletModel getWallet() {
        return wallet.get();
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
    }
}
