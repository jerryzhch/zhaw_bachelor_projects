package ch.zhaw.it.pm2.taskhunter.mvc.models.projects;

import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.Date;

/**
 * ProjectModel represents and stores the data of each Project created by Admin User
 * @author Agboola, Jeremiah (agboojer)
 */
public class ProjectModel {
    private final SimpleStringProperty projectName;
    private final SimpleStringProperty projectDescription;
    private final SimpleStringProperty projectOrganisationKey;
    private final SimpleObjectProperty<UserModel> projectManager;
    private final SimpleObjectProperty<Date> projectTimeCreation;
    private final SimpleObjectProperty<BigDecimal> projectId;
    private final SimpleListProperty<TaskModel> projectTaskList;

    public ProjectModel(SimpleStringProperty projectName, SimpleStringProperty projectDescription, SimpleStringProperty projectOrganisationKey, SimpleObjectProperty<UserModel> projectManager, SimpleObjectProperty<Date> projectTimeCreation, SimpleObjectProperty<BigDecimal> projectId, SimpleListProperty<TaskModel> projectTaskList) {
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.projectOrganisationKey = projectOrganisationKey;
        this.projectManager = projectManager;
        this.projectTimeCreation = projectTimeCreation;
        this.projectId = projectId;
        this.projectTaskList = projectTaskList;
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

    public UserModel getProjectManager() {
        return projectManager.get();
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

    public SimpleObjectProperty<UserModel> projectManagerProperty() {
        return projectManager;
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

    public void setProjectManager(UserModel projectManager) {
        this.projectManager.set(projectManager);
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
