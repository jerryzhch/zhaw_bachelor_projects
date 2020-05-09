package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author: Tirabassi, Luca (tirabluc)
 * UserModel class represents the User from the backend.
 */
public class UserModel {

    private final UserStringProperties userStringProperties;
    private final UserObjectProperties userObjectProperties;
    private final UserListProperties userListProperties;


    public UserModel(UserStringProperties userStringProperties, UserObjectProperties userObjectProperties, UserListProperties userListProperties) {
        this.userStringProperties = userStringProperties;
        this.userObjectProperties = userObjectProperties;
        this.userListProperties = userListProperties;
    }

    public UserModel(UserStringCriteria userStringCriteria, UserObjectCriteria userObjectCriteria, UserListCriteria userListCriteria){
        this.userStringProperties =  new UserStringProperties(userStringCriteria);
        this.userObjectProperties = new UserObjectProperties(userObjectCriteria);
        this.userListProperties = new UserListProperties(userListCriteria);
    }

    /**
     * Adds experience points to the current experience balance.
     *
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.userObjectProperties.addExperience(experience);
    }


    /*
     * The String getter methods.
     * */

    public String getUsername() {
        return this.userStringProperties.getUsername();
    }

    public String getFirstName() {
        return this.userStringProperties.getFirstName();
    }

    public String getLastName() {
        return this.userStringProperties.getLastName();
    }

    public String getPhone() {
        return this.userStringProperties.getPhone();
    }

    public String getEmail() {
        return this.userStringProperties.getEmail();
    }

    public String getPasswordHash() {
        return this.userStringProperties.getPasswordHash();
    }

    /*
     * The String properties.
     * */
    public SimpleStringProperty lastNameProperty() {
        return this.userStringProperties.lastNameProperty();
    }

    public SimpleStringProperty usernameProperty() {
        return this.userStringProperties.usernameProperty();
    }

    public SimpleStringProperty firstNameProperty() { return this.userStringProperties.firstNameProperty(); }

    public SimpleStringProperty phoneProperty() {
        return this.userStringProperties.phoneProperty();
    }

    public SimpleStringProperty emailProperty() {
        return this.userStringProperties.emailProperty();
    }

    public SimpleStringProperty passwordHashProperty() {
        return this.userStringProperties.passwordHashProperty();
    }

    /*
     * The String setter methods.
     * */
    public void setUsername(String username) {
        this.userStringProperties.setUsername(username);
    }

    public void setFirstName(String firstName) {
        this.userStringProperties.setFirstName(firstName);
    }

    public void setLastName(String lastName) {
        this.userStringProperties.setLastName(lastName);
    }

    public void setPhone(String phone) {
        this.userStringProperties.setPhone(phone);
    }

    public void setEmail(String email) {
        this.userStringProperties.setEmail(email);
    }

    public void setPasswordHash(String passwordHash) {
        this.userStringProperties.setPasswordHash(passwordHash);
    }

    /*
     * The Object getter methods.
     * */
    public BigDecimal getUserId() {
        return userObjectProperties.getUserId();
    }

    public BigDecimal getExperiencePoints() {
        return userObjectProperties.getExperiencePoints();
    }

    public WalletModel getWallet() {
        return userObjectProperties.getWallet();
    }

    public AddressModel getAddress() {
        return userObjectProperties.getAddress();
    }

    /*
     * The Object properties.
     * */
    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return userObjectProperties.experiencePointsProperty();
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return userObjectProperties.walletProperty();
    }

    public SimpleObjectProperty<AddressModel> addressProperty() {
        return userObjectProperties.addressProperty();
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userObjectProperties.userIdProperty();
    }

    /*
     * The Object setter methods.
     * */
    public void setUserId(BigDecimal userId) {
        userObjectProperties.setUserId(userId);
    }

    public void setExperiencePoints(BigDecimal experiencePoints) {
        userObjectProperties.setExperiencePoints(experiencePoints);
    }

    public void setWallet(WalletModel wallet) {
        userObjectProperties.setWallet(wallet);
    }

    public void setAddress(AddressModel address) {
        userObjectProperties.setAddress(address);
    }


    /*
     * The list getter methods.
     * */
    public ObservableList<PrivilegeModel> getPrivileges() {
        return this.userListProperties.getPrivileges();
    }

    public ObservableList<BigDecimal> getCurrentTasks() {
        return this.userListProperties.getCurrentTasks();
    }

    public ObservableList<String> getOrganizations() {
        return this.userListProperties.getOrganizations();
    }

    /*
     * The list properties.
     * */
    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return this.userListProperties.privilegesProperty();
    }

    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return this.userListProperties.currentTasksProperty();
    }

    public SimpleListProperty<String> organizationsProperty() {
        return this.userListProperties.organizationsProperty();
    }

    /*
     * The list setter methods.
     * */
    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.userListProperties.setPrivileges(privileges);
    }

    public void setPrivilegesList(List<PrivilegeModel> privilegesList) {
        this.userListProperties.setPrivilegesList(privilegesList);
    }

    public void setCurrentTasks(ObservableList<BigDecimal> currentTasks) {
        this.userListProperties.setCurrentTasks(currentTasks);
    }

    public void setOrganizations(ObservableList<String> organizations) {
        this.userListProperties.setOrganizations(organizations);
    }

}
