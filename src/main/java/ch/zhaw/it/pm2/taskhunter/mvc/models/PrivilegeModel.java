package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;

/**
 * @author: Tirabassi, Luca (tirabluc)
 * Privilege model representing the Privilege Object from the backend.
 */
public class PrivilegeModel {

    private final SimpleObjectProperty<BigDecimal> privilegeId;
    private final StringProperty privilegeName;

    public PrivilegeModel(SimpleObjectProperty<BigDecimal> privilegeId, StringProperty privilegeName) {
        this.privilegeId = privilegeId;
        this.privilegeName = privilegeName;
    }

    /*
    * The getter methods.
    * */
    public BigDecimal getPrivilegeId() {
        return privilegeId.get();
    }

    public String getPrivilegeName() {
        return privilegeName.get();
    }

    public void setPrivilegeName(String privilegeName) {
        this.privilegeName.set(privilegeName);
    }

    /*
    * The Properties
    * */
    public StringProperty privilegeNameProperty() {
        return privilegeName;
    }

    public SimpleObjectProperty<BigDecimal> privilegeIdProperty() {
        return privilegeId;
    }
}
