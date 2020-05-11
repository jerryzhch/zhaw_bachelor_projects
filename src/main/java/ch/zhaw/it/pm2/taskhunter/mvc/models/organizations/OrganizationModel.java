package ch.zhaw.it.pm2.taskhunter.mvc.models.organizations;


import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/**
 * OrganisationModel representing the organization.
 *
 * @author: Tirabassi, Luca (tirabluc)
 */
public class OrganizationModel {
    private final SimpleObjectProperty<BigDecimal> organizationId;
    private final StringProperty organizationKey;
    private final StringProperty organizationName;
    private final SimpleListProperty<ProjectModel> organizationProjectList;

    public OrganizationModel(BigDecimal organizationId, String organizationKey, String organizationName, List<ProjectModel> organizationProjectList) {
        this.organizationId = new SimpleObjectProperty<>(organizationId);
        this.organizationKey = new SimpleStringProperty(organizationKey);
        this.organizationName = new SimpleStringProperty(organizationName);
        this.organizationProjectList = new SimpleListProperty<>(FXCollections.observableArrayList(organizationProjectList));
    }

    public OrganizationModel(SimpleObjectProperty<BigDecimal> organizationId, StringProperty organizationKey, StringProperty organizationName, SimpleListProperty<ProjectModel> organizationProjectList) {
        this.organizationId = organizationId;
        this.organizationKey = organizationKey;
        this.organizationName = organizationName;
        this.organizationProjectList = organizationProjectList;
    }

    /*
     * Getter methods
     * */
    public BigDecimal getOrganizationId() {
        return organizationId.get();
    }

    public String getOrganizationKey() {
        return organizationKey.get();
    }

    public String getOrganizationName() {
        return organizationName.get();
    }

    public ObservableList<ProjectModel> getOrganizationProjectList() {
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

    public void setOrganizationProjectList(ObservableList<ProjectModel> organizationProjectList) {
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

    public SimpleListProperty<ProjectModel> organizationProjectListProperty() {
        return organizationProjectList;
    }
}
