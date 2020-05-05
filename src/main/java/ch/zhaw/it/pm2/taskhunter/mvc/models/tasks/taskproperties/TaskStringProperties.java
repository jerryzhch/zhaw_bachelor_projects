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
    private final SimpleStringProperty taskProjectBelongingId;

    public TaskStringProperties(SimpleStringProperty taskName,
                                SimpleStringProperty taskDescription,
                                SimpleStringProperty taskActionButtonText,
                                SimpleStringProperty taskOrganisationKey, SimpleStringProperty taskProjectBelongingId) {
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskActionButtonText = taskActionButtonText;
        this.taskOrganisationKey = taskOrganisationKey;
        this.taskProjectBelongingId = taskProjectBelongingId;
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
        return taskProjectBelongingId.get();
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
        return taskProjectBelongingId;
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
        this.taskProjectBelongingId.set(taskProjectBelongingId);
    }
}
