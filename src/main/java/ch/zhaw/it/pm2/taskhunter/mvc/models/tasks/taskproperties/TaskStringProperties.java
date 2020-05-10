package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import javafx.beans.property.SimpleStringProperty;

/**
 * This class holds Properties of type String and offers public getter and setter methods
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskStringProperties {
    private final SimpleStringProperty taskName;
    private final SimpleStringProperty taskDescription;
    private final SimpleStringProperty taskActionButtonText;
    private final SimpleStringProperty taskOrganisationKey;
    private final SimpleStringProperty taskProjectBelongingName;
    private final SimpleStringProperty taskOccupiedBy;

    public TaskStringProperties(String taskName,
                                String taskDescription,
                                String taskActionButtonText,
                                String taskOrganisationKey, String taskProjectBelongingId,
                                String taskOccupiedBy) {
        this.taskName = new SimpleStringProperty(taskName);
        this.taskDescription = new SimpleStringProperty(taskDescription);
        this.taskActionButtonText = new SimpleStringProperty(taskActionButtonText);
        this.taskOrganisationKey = new SimpleStringProperty(taskOrganisationKey);
        this.taskProjectBelongingName = new SimpleStringProperty(taskProjectBelongingId);
        this.taskOccupiedBy = new SimpleStringProperty(taskOccupiedBy);
    }

    // the get methods
    public String getTaskName() {
        return taskName.get();
    }

    public String getTaskDescription() {
        return taskDescription.get();
    }

    public String getTaskActionButtonText() {
        return taskActionButtonText.get();
    }

    public String getTaskOrganisationKey() {
        return taskOrganisationKey.get();
    }

    public String getTaskProjectBelongingId() {
        return taskProjectBelongingName.get();
    }

    public String getTaskOccupiedBy() {
        return taskOccupiedBy.get();
    }


    // the get property methods
    public SimpleStringProperty taskNameProperty() {
        return taskName;
    }

    public SimpleStringProperty taskDescriptionProperty() {
        return taskDescription;
    }

    public SimpleStringProperty taskActionButtonTextProperty() {
        return taskActionButtonText;
    }

    public SimpleStringProperty taskOrganisationKeyProperty() {
        return taskOrganisationKey;
    }

    public SimpleStringProperty TaskProjectBelongingIdProperty() {
        return taskProjectBelongingName;
    }

    public SimpleStringProperty taskOccupiedByProperty() {
        return taskOccupiedBy;
    }

    // the set methods
    public void setTaskName(String taskName) {
        this.taskName.set(taskName);
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription.set(taskDescription);
    }

    public void setTaskActionButtonText(String taskActionButtonText) {
        this.taskActionButtonText.set(taskActionButtonText);
    }

    public void setTaskOrganisationKey(String taskOrganisationKey) {
        this.taskOrganisationKey.set(taskOrganisationKey);
    }

    public void setTaskProjectBelongingId(String taskProjectBelongingId) {
        this.taskProjectBelongingName.set(taskProjectBelongingId);
    }

    public void setTaskOccupiedBy(String taskOccupiedBy) {
        this.taskOccupiedBy.set(taskOccupiedBy);
    }
}
