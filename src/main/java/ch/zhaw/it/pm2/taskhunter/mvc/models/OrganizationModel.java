package ch.zhaw.it.pm2.taskhunter.mvc.models;


import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;


/**
 * OrganizationModel representing the Organization.
 * @Author: Luca Tirabacci (tirabluc)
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

    public BigDecimal getOrganizationId() {
        return organizationId.get();
    }

    public SimpleObjectProperty<BigDecimal> organizationIdProperty() {
        return organizationId;
    }

    public String getOrganizationKey() {
        return organizationKey.get();
    }

    public StringProperty organizationKeyProperty() {
        return organizationKey;
    }

    public String getOrganizationName() {
        return organizationName.get();
    }

    public StringProperty organizationNameProperty() {
        return organizationName;
    }

    public AddressModel getOrganizationAddress() {
        return organizationAddress.get();
    }

    public SimpleObjectProperty<AddressModel> organizationAddressProperty() {
        return organizationAddress;
    }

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
}
