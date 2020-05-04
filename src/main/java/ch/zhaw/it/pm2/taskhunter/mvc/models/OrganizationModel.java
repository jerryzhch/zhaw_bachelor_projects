package ch.zhaw.it.pm2.taskhunter.mvc.models;


import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;


/**
 * OrganizationModel representing the organization.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class OrganizationModel {
    private final SimpleObjectProperty<BigDecimal> organizationId;
    private final StringProperty organizationKey;
    private final StringProperty organizationName;
    private final SimpleObjectProperty<AddressModel> organizationAddress;

    public OrganizationModel(SimpleObjectProperty<BigDecimal> organizationId, StringProperty organizationKey, StringProperty organizationName, SimpleObjectProperty<AddressModel> organizationAddress){
        this.organizationId = organizationId;
        this.organizationKey = organizationKey;
        this.organizationName = organizationName;
        this.organizationAddress = organizationAddress;
    }

    /*
    * Getter methods
    * */
    public BigDecimal getOrganizationId() {
        return organizationId.get();
    }

    public AddressModel getOrganizationAddress() {
        return organizationAddress.get();
    }

    public String getOrganizationKey() {
        return organizationKey.get();
    }

    public String getOrganizationName() {
        return organizationName.get();
    }

    /*
     * The set methods.
     * */
    public void setOrganizationId(BigDecimal organizationId) {
        this.organizationId.set(organizationId);
    }

    public void setOrganizationKey(String organizationKey) {
        this.organizationKey.set(organizationKey);
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName.set(organizationName);
    }

    public void setOrganizationAddress(AddressModel organizationAddress) {
        this.organizationAddress.set(organizationAddress);
    }

    /*
    * Properties
    * */
    public SimpleObjectProperty<BigDecimal> organizationIdProperty() {
        return organizationId;
    }

    public StringProperty organizationKeyProperty() {
        return organizationKey;
    }

    public StringProperty organizationNameProperty() {
        return organizationName;
    }

    public SimpleObjectProperty<AddressModel> organizationAddressProperty() {
        return organizationAddress;
    }
}
