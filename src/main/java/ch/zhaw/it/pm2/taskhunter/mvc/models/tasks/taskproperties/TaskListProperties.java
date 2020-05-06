package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import javafx.beans.property.ListProperty;
import javafx.collections.ObservableList;

/**
 * This class holds Properties of type List and offers public getter and setter methods
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskListProperties {
    private final ListProperty<String> taskRoleRequirements;
    private final ListProperty<String> taskSkillRequirements;

    public TaskListProperties(ListProperty<String> taskRoleRequirements, ListProperty<String> taskSkillRequirements) {
        this.taskRoleRequirements = taskRoleRequirements;
        this.taskSkillRequirements = taskSkillRequirements;
    }

    // the get methods
    public ObservableList<String> getTaskRoleRequirements() {
        return taskRoleRequirements.get();
    }

    public ObservableList<String> getTaskSkillRequirements() {
        return taskSkillRequirements.get();
    }

    public ListProperty<String> taskSkillRequirementsProperty() {
        return taskSkillRequirements;
    }

    // the property methods
    public ListProperty<String> taskRoleRequirementsProperty() {
        return taskRoleRequirements;
    }

    // the set methods
    public void setTaskRoleRequirements(ObservableList<String> taskRoleRequirements) {
        this.taskRoleRequirements.set(taskRoleRequirements);
    }

    public void setTaskSkillRequirements(ObservableList<String> taskSkillRequirements) {
        this.taskSkillRequirements.set(taskSkillRequirements);
    }

    // the methods to add one skill/role to dedicated list

    public void addTaskRoleRequirement(String taskRoleRequirement) {
        this.taskRoleRequirements.add(taskRoleRequirement);
    }

    public void addTaskSkillRequirement(String taskSkillRequirement) {
        this.taskSkillRequirements.add(taskSkillRequirement);
    }
}
