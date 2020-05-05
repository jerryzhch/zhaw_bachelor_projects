package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks;

import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.enums.SkillType;
import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskListProperties;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskObjectProperties;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskStringProperties;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * TaskModel implements the Model property for each task created in the application within the MVC-Pattern. It receives
 * initial data and data from the Controller, stores them into the fields and notifies the Controller
 * through the bind methods, if updates to the View are necessary.
 *
 * @author: Agboola, Jeremiah (agboojer)
 */
public class TaskModel {
    TaskStringProperties stringProperties;
    TaskObjectProperties objectProperties;
    TaskListProperties listProperties;
    private final SimpleBooleanProperty taskOccupied;

    public TaskModel(TaskStringProperties stringProperties, TaskObjectProperties objectProperties, TaskListProperties listProperties, SimpleBooleanProperty taskOccupied) {
        this.stringProperties = stringProperties;
        this.objectProperties = objectProperties;
        this.listProperties = listProperties;
        this.taskOccupied = taskOccupied;
    }

    // the get methods
    public String getTaskName() {
        return stringProperties.getTaskName();
    }

    public String getTaskDescription() {
        return stringProperties.getTaskDescription();
    }

    public String getTaskActionButtonText() {
        return stringProperties.getTaskActionButtonText();
    }

    public String getTaskOrganisationKey() {
        return stringProperties.getTaskOrganisationKey();
    }

    public String getTaskProjectBelongingId() {
        return stringProperties.getTaskProjectBelongingId();
    }

    public BigDecimal getTaskId() {
        return objectProperties.getTaskId();
    }

    public BigDecimal getTaskPoints() {
        return objectProperties.getTaskPoints();
    }

    public TaskTypes getTaskCategory() {
        return objectProperties.getTaskCategory();
    }

    public ObservableList<RoleTypes> getTaskRoleRequirements() {
        return listProperties.getTaskRoleRequirements();
    }

    public ObservableList<SkillType> getTaskSkillRequirements() {
        return listProperties.getTaskSkillRequirements();
    }

    public boolean isTaskOccupied() {
        return taskOccupied.get();
    }

    public UserModel getTaskOccupiedBy() {
        return objectProperties.getTaskOccupiedBy();
    }
    // end of get methods

    // the set methods
    public void setTaskName(String taskName) {
        this.stringProperties.setTaskName(taskName);
    }

    public void setTaskDescription(String taskDescription) {
        this.stringProperties.setTaskDescription(taskDescription);
    }

    public void setTaskActionButtonText(String taskActionButtonText) {
        this.stringProperties.setTaskActionButtonText(taskActionButtonText);
    }

    public void setTaskOrganisationKey(String taskOrganisationKey) {
        this.stringProperties.setTaskOrganisationKey(taskOrganisationKey);
    }

    public void setTaskProjectBelongingId(String taskProjectBelongingId) {
        this.stringProperties.setTaskProjectBelongingId(taskProjectBelongingId);
    }

    public void setTaskId(BigDecimal taskId) {
        this.objectProperties.setTaskId(taskId);
    }

    public void setTaskPoints(BigDecimal taskPoints) {
        this.objectProperties.setTaskPoints(taskPoints);
    }

    public void setTaskCategory(TaskTypes taskCategory) {
        this.objectProperties.setTaskCategory(taskCategory);
    }

    public void setTaskRoleRequirements(ObservableList<RoleTypes> taskRoleRequirements) {
        this.listProperties.setTaskRoleRequirements(taskRoleRequirements);
    }

    public void setTaskSkillRequirements(ObservableList<SkillType> taskSkillRequirements) {
        this.listProperties.setTaskSkillRequirements(taskSkillRequirements);
    }

    public void setTaskOccupied(boolean taskOccupied) {
        this.taskOccupied.set(taskOccupied);
    }

    public void setTaskOccupiedBy(UserModel taskOccupiedBy) {
        this.objectProperties.setTaskOccupiedBy(taskOccupiedBy);
    }
    // end of set methods

    // the methods to add one skill/role to dedicated list
    public void addTaskRoleRequirement(RoleTypes taskRoleRequirement) {
        this.listProperties.addTaskRoleRequirement(taskRoleRequirement);
    }

    public void addTaskSkillRequirement(SkillType taskSkillRequirement) {
        this.listProperties.addTaskSkillRequirement(taskSkillRequirement);
    }
}