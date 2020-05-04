package ch.zhaw.it.pm2.taskhunter.mvc.models;

import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.enums.SkillType;
import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * TaskModel implements the Model property for each task created in the application within the MVC-Pattern. It receives
 * initial data and data from the Controller, stores them into the fields and notifies the Controller
 * through the bind methods, if updates to the View are necessary.
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class TaskModel {
    private final SimpleStringProperty taskName;
    private final SimpleObjectProperty<BigDecimal> taskId;
    private final SimpleStringProperty taskDescription;
    private final SimpleObjectProperty<BigDecimal> taskPoints;
    private final SimpleObjectProperty<TaskTypes> taskCategory;
    private final ListProperty<RoleTypes> taskRoleRequirements;
    private final ListProperty<SkillType> taskSkillRequirements;
    private final SimpleBooleanProperty taskOccupied;
    private final SimpleObjectProperty<UserModel> taskOccupiedBy;
    private final SimpleStringProperty taskActionButtonText;
    private final SimpleStringProperty taskOrganisationKey;

    public TaskModel(SimpleStringProperty taskName, SimpleObjectProperty<BigDecimal> taskId, SimpleStringProperty taskDescription, SimpleObjectProperty<BigDecimal> taskPoints, SimpleObjectProperty<TaskTypes> taskCategory, ListProperty<RoleTypes> taskRoleRequirements, ListProperty<SkillType> taskSkillRequirements, SimpleBooleanProperty taskOccupied, SimpleObjectProperty<UserModel> taskOccupiedBy, SimpleStringProperty taskActionButtonText, SimpleStringProperty taskOrganisationKey) {
        this.taskName = taskName;
        this.taskId = taskId;
        this.taskDescription = taskDescription;
        this.taskPoints = taskPoints;
        this.taskCategory = taskCategory;
        this.taskRoleRequirements = taskRoleRequirements;
        this.taskSkillRequirements = taskSkillRequirements;
        this.taskOccupied = taskOccupied;
        this.taskOccupiedBy = taskOccupiedBy;
        this.taskActionButtonText = taskActionButtonText;
        this.taskOrganisationKey = taskOrganisationKey;
    }

    /**
     * The get methods
     */
    public String getTaskName() {
        return taskName.get();
    }

    public BigDecimal getTaskId() {
        return taskId.get();
    }

    public String getTaskDescription() {
        return taskDescription.get();
    }

    public BigDecimal getTaskPoints() {
        return taskPoints.get();
    }

    public TaskTypes getTaskCategory() {
        return taskCategory.get();
    }

    public ObservableList<RoleTypes> getTaskRoleRequirements() {
        return taskRoleRequirements.get();
    }

    public ObservableList<SkillType> getTaskSkillRequirements() {
        return taskSkillRequirements.get();
    }

    public boolean isTaskOccupied() {
        return taskOccupied.get();
    }

    public UserModel getTaskOccupiedBy() {
        return taskOccupiedBy.get();
    }

    public String getTaskActionButtonText() {
        return taskActionButtonText.get();
    }

    public String getTaskOrganisationKey() {
        return taskOrganisationKey.get();
    }

    public String taskOrganisationKeyProperty() {
        return taskOrganisationKey.get();
    }

    /**
     * The set methods
     */
    public void setTaskName(String taskName) {
        this.taskName.set(taskName);
    }

    public void setTaskId(BigDecimal taskId) {
        this.taskId.set(taskId);
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription.set(taskDescription);
    }

    public void setTaskPoints(BigDecimal taskPoints) {
        this.taskPoints.set(taskPoints);
    }

    public void setTaskCategory(TaskTypes taskCategory) {
        this.taskCategory.set(taskCategory);
    }

    public void setTaskRoleRequirements(ObservableList<RoleTypes> taskRoleRequirements) {
        this.taskRoleRequirements.set(taskRoleRequirements);
    }

    public void setTaskSkillRequirements(ObservableList<SkillType> taskSkillRequirements) {
        this.taskSkillRequirements.set(taskSkillRequirements);
    }

    public void setTaskOccupied(boolean taskOccupied) {
        this.taskOccupied.set(taskOccupied);
    }

    public void setTaskOccupiedBy(UserModel taskOccupiedBy) {
        this.taskOccupiedBy.set(taskOccupiedBy);
    }

    public void setTaskActionButtonText(String taskActionButtonText) {
        this.taskActionButtonText.set(taskActionButtonText);
    }

    public void setTaskOrganisationKey(String taskOrganisationKey) {
        this.taskOrganisationKey.set(taskOrganisationKey);
    }


    /**
     * the methods to add one skill/role to dedicated list
     */
    public void addTaskRoleRequirement(RoleTypes taskRoleRequirement) {
        this.taskRoleRequirements.add(taskRoleRequirement);
    }

    public void addTaskSkillRequirement(SkillType taskSkillRequirement) {
        this.taskSkillRequirements.add(taskSkillRequirement);
    }
}