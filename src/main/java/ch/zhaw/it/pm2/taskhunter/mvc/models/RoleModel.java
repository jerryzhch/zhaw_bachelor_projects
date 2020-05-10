package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleStringProperty;

/**
 * @author: Tirabassi, Luca (tirabluc)
 * Role model representing the Role Object from the backend.
 */
public class RoleModel {

    private final SimpleStringProperty organizationKey;
    private final SimpleStringProperty roleName;

    public RoleModel(SimpleStringProperty organizationKey, SimpleStringProperty roleName) {
        this.organizationKey = organizationKey;
        this.roleName = roleName;
    }

    public RoleModel(String organizationKey, String roleName) {
        this.organizationKey = new SimpleStringProperty(organizationKey);
        this.roleName = new SimpleStringProperty(roleName);
    }

    /*
     * The getter methods.
     * */

    public String getOrganizationKey() {
        return organizationKey.get();
    }

    public String getRoleName() {
        return roleName.get();
    }

    /*
     * The Properties
     * */
    public SimpleStringProperty roleNameProperty() {
        return roleName;
    }

    public SimpleStringProperty organizationProperty() {
        return organizationKey;
    }

    /*
     * Setter methods.
     * */
    public void setOrganizationKey(String organizationKey) {
        this.organizationKey.set(organizationKey);
    }

    public void setRoleName(String roleName) {
        this.roleName.set(roleName);
    }
}
