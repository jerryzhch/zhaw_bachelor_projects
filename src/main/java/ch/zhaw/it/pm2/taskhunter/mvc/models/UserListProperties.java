package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.List;

/**
 * UserListProperties class to bundle all the SimpleListProperty types from the user.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserListProperties {

    private final SimpleListProperty<PrivilegeModel> privileges;
    private final SimpleListProperty<BigDecimal> currentTasks;
    private final SimpleListProperty<BigDecimal> organizations;

    public UserListProperties(SimpleListProperty<PrivilegeModel> privileges, SimpleListProperty<BigDecimal> currentTasks, SimpleListProperty<BigDecimal> organizations) {
        this.privileges = privileges;
        this.currentTasks = currentTasks;
        this.organizations = organizations;
    }

    public UserListProperties(List<PrivilegeModel> privileges, List<BigDecimal> currentTasks, List<BigDecimal> organizations) {
        this.privileges = new SimpleListProperty<>(FXCollections.observableArrayList(privileges));
        this.currentTasks = new SimpleListProperty<>(FXCollections.observableArrayList(currentTasks));
        this.organizations = new SimpleListProperty<>(FXCollections.observableArrayList(organizations));
    }

    public UserListProperties(UserListCriteria userListCriteria) {
        this.privileges = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getPrivileges()));
        this.currentTasks = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getCurrentTasks()));
        this.organizations = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getOrganizations()));
    }

    /*
     * The getter methods.
     * */
    public ObservableList<PrivilegeModel> getPrivileges() {
        return privileges.get();
    }

    public ObservableList<BigDecimal> getCurrentTasks() {
        return currentTasks.get();
    }

    public ObservableList<BigDecimal> getOrganizations() {
        return organizations.get();
    }

    /*
     * The properties.
     * */
    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return privileges;
    }

    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return currentTasks;
    }

    public SimpleListProperty<BigDecimal> organizationsProperty() {
        return organizations;
    }

    /*
     * The setter methods.
     * */
    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.privileges.set(privileges);
    }

    public void setCurrentTasks(ObservableList<BigDecimal> currentTasks) {
        this.currentTasks.set(currentTasks);
    }

    public void setOrganizations(ObservableList<BigDecimal> organizations) {
        this.organizations.set(organizations);
    }
}
