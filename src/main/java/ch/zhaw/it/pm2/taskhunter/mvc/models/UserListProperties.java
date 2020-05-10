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

    private final SimpleListProperty<RoleModel> roles;
    private final SimpleListProperty<BigDecimal> currentTasks;
    private final SimpleListProperty<String> organizations;
    private final SimpleListProperty<String> skills;

    public UserListProperties(UserListCriteria userListCriteria) {
        this.roles = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getRoles()));
        this.currentTasks = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getCurrentTasks()));
        this.organizations = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getOrganizations()));
        this.skills = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getSkills()));
    }

    /*
     * The getter methods.
     * */
    public ObservableList<RoleModel> getRoles() {
        return roles.get();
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
    public SimpleListProperty<RoleModel> rolesProperty() {
        return roles;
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
    public void setRoles(ObservableList<RoleModel> roles) {
        this.roles.set(roles);
    }

    public void setRolesList(List<RoleModel> rolesList) {
        this.roles.set(new SimpleListProperty<>(FXCollections.observableArrayList(rolesList)));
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
