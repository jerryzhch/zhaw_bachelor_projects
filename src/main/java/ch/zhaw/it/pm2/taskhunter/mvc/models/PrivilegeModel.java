package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleStringProperty;

/**
 * @author: Tirabassi, Luca (tirabluc)
 * Privilege model representing the Privilege Object from the backend.
 */
public class PrivilegeModel {

    private final SimpleStringProperty organizationKey;
    private final SimpleStringProperty privilegeName;

    public PrivilegeModel(SimpleStringProperty organizationKey, SimpleStringProperty privilegeName) {
        this.organizationKey = organizationKey;
        this.privilegeName = privilegeName;
    }

    public PrivilegeModel(String organizationKey, String privilegeName) {
        this.organizationKey = new SimpleStringProperty(organizationKey);
        this.privilegeName = new SimpleStringProperty(privilegeName);
    }

    /*
     * The getter methods.
     * */

    public String getPrivilegeId() {
        return organizationKey.get();
    }

    public String getPrivilegeName() {
        return privilegeName.get();
    }

    /*
     * The Properties
     * */
    public SimpleStringProperty privilegeNameProperty() {
        return privilegeName;
    }

    public SimpleStringProperty privilegeIdProperty() {
        return organizationKey;
    }

    /*
     * Setter methods.
     * */
    public void setPrivilegeId(String organizationKey) {
        this.organizationKey.set(organizationKey);
    }

    public void setPrivilegeName(String privilegeName) {
        this.privilegeName.set(privilegeName);
    }
}
