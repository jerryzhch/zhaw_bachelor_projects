package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

/**
 * This class holds Properties of type Object and offers public getter and setter methods
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskObjectProperties {
    private final SimpleObjectProperty<BigDecimal> taskId;
    private final SimpleObjectProperty<BigDecimal> taskPoints;
    private final SimpleObjectProperty<UserModel> taskOccupiedBy;
    private final SimpleObjectProperty<TaskTypes> taskCategory;

    public TaskObjectProperties(SimpleObjectProperty<BigDecimal> taskId,
                                SimpleObjectProperty<BigDecimal> taskPoints,
                                SimpleObjectProperty<UserModel> taskOccupiedBy,
                                SimpleObjectProperty<TaskTypes> taskCategory) {
        this.taskId = taskId;
        this.taskPoints = taskPoints;
        this.taskOccupiedBy = taskOccupiedBy;
        this.taskCategory = taskCategory;
    }

    // the get methods
    public BigDecimal getTaskId() {
        return taskId.get();
    }

    public BigDecimal getTaskPoints() {
        return taskPoints.get();
    }

    public UserModel getTaskOccupiedBy() {
        return taskOccupiedBy.get();
    }

    public TaskTypes getTaskCategory() {
        return taskCategory.get();
    }

    // the property methods
    public SimpleObjectProperty<BigDecimal> taskIdProperty() {
        return taskId;
    }

    public SimpleObjectProperty<BigDecimal> taskPointsProperty() {
        return taskPoints;
    }

    public SimpleObjectProperty<UserModel> taskOccupiedByProperty() {
        return taskOccupiedBy;
    }

    public SimpleObjectProperty<TaskTypes> taskCategoryProperty() {
        return taskCategory;
    }

    // the set methods
    public void setTaskId(BigDecimal taskId) {
        this.taskId.set(taskId);
    }

    public void setTaskPoints(BigDecimal taskPoints) {
        this.taskPoints.set(taskPoints);
    }

    public void setTaskOccupiedBy(UserModel taskOccupiedBy) {
        this.taskOccupiedBy.set(taskOccupiedBy);
    }

    public void setTaskCategory(TaskTypes taskCategory) {
        this.taskCategory.set(taskCategory);
    }
}
