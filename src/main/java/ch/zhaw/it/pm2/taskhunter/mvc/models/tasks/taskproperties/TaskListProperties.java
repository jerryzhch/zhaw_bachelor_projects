package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * This class holds Properties of type List and offers public getter and setter methods
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskListProperties {
    private final SimpleListProperty<String> taskRoleRequirements;
    private final SimpleListProperty<String> taskSkillRequirements;

    public TaskListProperties(List<String> taskRoleRequirements, List<String> taskSkillRequirements) {
        this.taskRoleRequirements = new SimpleListProperty<>(FXCollections.observableArrayList(taskRoleRequirements));
        this.taskSkillRequirements = new SimpleListProperty<>(FXCollections.observableArrayList(taskSkillRequirements));
    }

    /*
     * Getter methods
     * */
    public ObservableList<String> getTaskRoleRequirements() {
        return taskRoleRequirements.get();
    }

    public ObservableList<String> getTaskSkillRequirements() {
        return taskSkillRequirements.get();
    }

    /*
     * Properties
     * */
    public SimpleListProperty<String> taskSkillRequirementsProperty() {
        return taskSkillRequirements;
    }

    public SimpleListProperty<String> taskRoleRequirementsProperty() {
        return taskRoleRequirements;
    }

    /*
     * The set methods.
     * */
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
