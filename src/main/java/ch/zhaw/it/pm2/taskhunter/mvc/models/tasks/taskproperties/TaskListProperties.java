package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.enums.SkillType;
import javafx.beans.property.ListProperty;
import javafx.collections.ObservableList;

/**
 * This class holds Properties of type List and offers public getter and setter methods
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskListProperties {
    private final ListProperty<RoleTypes> taskRoleRequirements;
    private final ListProperty<SkillType> taskSkillRequirements;

    public TaskListProperties(ListProperty<RoleTypes> taskRoleRequirements, ListProperty<SkillType> taskSkillRequirements) {
        this.taskRoleRequirements = taskRoleRequirements;
        this.taskSkillRequirements = taskSkillRequirements;
    }

    // the get methods
    public ObservableList<RoleTypes> getTaskRoleRequirements() {
        return taskRoleRequirements.get();
    }

    public ObservableList<SkillType> getTaskSkillRequirements() {
        return taskSkillRequirements.get();
    }

    public ListProperty<SkillType> taskSkillRequirementsProperty() {
        return taskSkillRequirements;
    }

    // the property methods
    public ListProperty<RoleTypes> taskRoleRequirementsProperty() {
        return taskRoleRequirements;
    }

    // the set methods
    public void setTaskRoleRequirements(ObservableList<RoleTypes> taskRoleRequirements) {
        this.taskRoleRequirements.set(taskRoleRequirements);
    }

    public void setTaskSkillRequirements(ObservableList<SkillType> taskSkillRequirements) {
        this.taskSkillRequirements.set(taskSkillRequirements);
    }

    // the methods to add one skill/role to dedicated list

    public void addTaskRoleRequirement(RoleTypes taskRoleRequirement) {
        this.taskRoleRequirements.add(taskRoleRequirement);
    }

    public void addTaskSkillRequirement(SkillType taskSkillRequirement) {
        this.taskSkillRequirements.add(taskSkillRequirement);
    }
}
