package ch.zhaw.it.pm2.taskhunter.mvc.models.projects;

import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * ProjectModel represents and stores the data of each Project created by Admin User
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class ProjectModel {
    private final SimpleStringProperty projectName;
    private final SimpleStringProperty projectDescription;
    private final SimpleStringProperty projectOrganisationKey;
    private final SimpleStringProperty nameOfprojectManager;
    private final SimpleObjectProperty<Date> projectTimeCreation;
    private final SimpleObjectProperty<BigDecimal> projectId;
    private final SimpleListProperty<TaskModel> projectTaskList;

    public ProjectModel(String projectName, String projectDescription, String projectOrganisationKey, String nameOfprojectManager, Date projectTimeCreation, BigDecimal projectId, List<TaskModel> projectTaskList) {
        this.projectName = new SimpleStringProperty(projectName);
        this.projectDescription = new SimpleStringProperty(projectDescription);
        this.projectOrganisationKey = new SimpleStringProperty(projectOrganisationKey);
        this.nameOfprojectManager = new SimpleStringProperty(nameOfprojectManager);
        this.projectTimeCreation = new SimpleObjectProperty<>(projectTimeCreation);
        this.projectId = new SimpleObjectProperty<>(projectId);
        this.projectTaskList = new SimpleListProperty<>(FXCollections.observableArrayList(projectTaskList));
    }

    // the get methods
    public String getProjectName() {
        return projectName.get();
    }

    public String getProjectDescription() {
        return projectDescription.get();
    }

    public String getProjectOrganisationKey() {
        return projectOrganisationKey.get();
    }

    public String getProjectManager() {
        return nameOfprojectManager.get();
    }

    public BigDecimal getProjectId() {
        return projectId.get();
    }

    public Date getProjectTimeCreation() {
        return projectTimeCreation.get();
    }

    public ObservableList<TaskModel> getProjectTaskList() {
        return projectTaskList.get();
    }
    // end of the get methods

    // the property methods
    public SimpleStringProperty projectNameProperty() {
        return projectName;
    }

    public SimpleStringProperty projectDescriptionProperty() {
        return projectDescription;
    }

    public SimpleStringProperty projectOrganisationKeyProperty() {
        return projectOrganisationKey;
    }

    public SimpleStringProperty projectManagerProperty() {
        return nameOfprojectManager;
    }

    public SimpleObjectProperty<Date> projectTimeCreationProperty() {
        return projectTimeCreation;
    }

    public SimpleObjectProperty<BigDecimal> projectIdProperty() {
        return projectId;
    }

    public SimpleListProperty<TaskModel> projectTaskListProperty() {
        return projectTaskList;
    }
    // end of the property methods

    // the set methods
    public void setProjectName(String projectName) {
        this.projectName.set(projectName);
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription.set(projectDescription);
    }

    public void setProjectOrganisationKey(String projectOrganisationKey) {
        this.projectOrganisationKey.set(projectOrganisationKey);
    }

    public void setProjectManager(String projectManager) {
        this.nameOfprojectManager.set(projectManager);
    }

    public void setProjectTimeCreation(Date projectTimeCreation) {
        this.projectTimeCreation.set(projectTimeCreation);
    }

    public void setProjectId(BigDecimal projectId) {
        this.projectId.set(projectId);
    }

    public void setProjectTaskList(ObservableList<TaskModel> projectTaskList) {
        this.projectTaskList.set(projectTaskList);
    }
    // end of the set methods
}
