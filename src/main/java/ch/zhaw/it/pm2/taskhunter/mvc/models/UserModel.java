package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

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

    /*
    * The getter methods.
    * */

    public UserStringProperties getUserStringProperties() {
        return userStringProperties;
    }

    public UserObjectProperties getUserObjectProperties() {
        return userObjectProperties;
    }

    public UserListProperties getUserListProperties() {
        return userListProperties;
    }

    /**
     * Adds experience points to the current experience balance.
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.userObjectProperties.addExperience(experience);
    }

}
