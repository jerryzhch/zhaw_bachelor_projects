package ch.zhaw.it.pm2.taskhunter.mvc.models;


import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;


/**
 * OrganisationModel representing the organization.
 *
 * @author: Tirabassi, Luca (tirabluc)
 */
public class OrganizationModel {
    private final SimpleObjectProperty<BigDecimal> organizationId;
    private final StringProperty organizationKey;
    private final StringProperty organizationName;
    private final SimpleObjectProperty<AddressModel> organizationAddress;
    private final SimpleObjectProperty<ProjectModel> organizationProjectList;

    public OrganizationModel(SimpleObjectProperty<BigDecimal> organizationId, StringProperty organizationKey, StringProperty organizationName, SimpleObjectProperty<AddressModel> organizationAddress, SimpleObjectProperty<ProjectModel> organizationProjectList) {
        this.organizationId = organizationId;
        this.organizationKey = organizationKey;
        this.organizationName = organizationName;
        this.organizationAddress = organizationAddress;
        this.organizationProjectList = organizationProjectList;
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

    public ProjectModel getOrganizationProjectList() {
        return organizationProjectList.get();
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

    public void setOrganizationProjectList(ProjectModel organizationProjectList) {
        this.organizationProjectList.set(organizationProjectList);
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

    public SimpleObjectProperty<ProjectModel> organizationProjectListProperty() {
        return organizationProjectList;
    }
}
