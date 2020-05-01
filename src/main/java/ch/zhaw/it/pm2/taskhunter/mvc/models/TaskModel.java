package ch.zhaw.it.pm2.taskhunter.mvc.models;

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
    private final SimpleObjectProperty<TaskCategory> taskCategory;
    private final ListProperty<Role> taskRoleRequirements;
    private final ListProperty<Skill> taskSkillRequirements;
    private final SimpleBooleanProperty taskOccupied;
    private final SimpleObjectProperty<User> taskOccupiedBy;
    private final SimpleStringProperty taskActionButtonText;

    // TODO: Temporary solution, should be refactored/replaced into separate file
    public enum TaskCategory {
        TODO, IN_PROGRESS, REVIEW, DONE
    }
    public enum Skill {
        JAVA, DOT_NET, AZURE, UX, BIG_DATA
    }
    public enum Role {
        DEV, ANALYST, UX
    }

    public TaskModel(SimpleStringProperty taskName, SimpleObjectProperty<BigDecimal> taskId, SimpleStringProperty taskDescription, SimpleObjectProperty<BigDecimal> taskPoints, SimpleObjectProperty<TaskCategory> taskCategory, ListProperty<Role> taskRoleRequirements, ListProperty<Skill> taskSkillRequirements, SimpleBooleanProperty taskOccupied, SimpleObjectProperty<User> taskOccupiedBy, SimpleStringProperty taskActionButtonText) {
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
    public TaskCategory getTaskCategory() {
        return taskCategory.get();
    }

    public ObservableList<Role> getTaskRoleRequirements() {
        return taskRoleRequirements.get();
    }

    public ObservableList<Skill> getTaskSkillRequirements() {
        return taskSkillRequirements.get();
    }

    public boolean isTaskOccupied() {
        return taskOccupied.get();
    }

    public User getTaskOccupiedBy() {
        return taskOccupiedBy.get();
    }

    public String getTaskActionButtonText() {
        return taskActionButtonText.get();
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

    public void setTaskCategory(TaskCategory taskCategory) {
        this.taskCategory.set(taskCategory);
    }

    public void setTaskRoleRequirements(ObservableList<Role> taskRoleRequirements) {
        this.taskRoleRequirements.set(taskRoleRequirements);
    }

    public void setTaskSkillRequirements(ObservableList<Skill> taskSkillRequirements) {
        this.taskSkillRequirements.set(taskSkillRequirements);
    }

    public void setTaskOccupied(boolean taskOccupied) {
        this.taskOccupied.set(taskOccupied);
    }

    public void setTaskOccupiedBy(User taskOccupiedBy) {
        this.taskOccupiedBy.set(taskOccupiedBy);
    }

    public void setTaskActionButtonText(String taskActionButtonText) {
        this.taskActionButtonText.set(taskActionButtonText);
    }


    /**
     * the methods to add one skill/role to dedicated list
     */
    public void addTaskRoleRequirement(Role taskRoleRequirement) {
        this.taskRoleRequirements.add(taskRoleRequirement);
    }

    public void addTaskSkillRequirement(Skill taskSkillRequirement) {
        this.taskSkillRequirements.add(taskSkillRequirement);
    }
}