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
    private final SimpleListProperty<String> organizations;
    private final SimpleListProperty<String> skills;

    public UserListProperties(UserListCriteria userListCriteria) {
        this.privileges = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getPrivileges()));
        this.currentTasks = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getCurrentTasks()));
        this.organizations = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getOrganizations()));
        this.skills = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getSkills()));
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

    public ObservableList<String> getOrganizations() {
        return organizations.get();
    }

    public ObservableList<String> getSkills() { return skills.get(); }

    /*
     * The properties.
     * */
    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return privileges;
    }

    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return currentTasks;
    }

    public SimpleListProperty<String> organizationsProperty() {
        return organizations;
    }

    public SimpleListProperty<String> skillsProperty() { return skills; }

    /*
     * The setter methods.
     * */
    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.privileges.set(privileges);
    }

    public void setPrivilegesList(List<PrivilegeModel> privilegesList) {
        this.privileges.set(new SimpleListProperty<>(FXCollections.observableArrayList(privilegesList)));
    }

    public void setCurrentTasks(ObservableList<BigDecimal> currentTasks) {
        this.currentTasks.set(currentTasks);
    }

    public void setOrganizations(ObservableList<String> organizations) {
        this.organizations.set(organizations);
    }
}
