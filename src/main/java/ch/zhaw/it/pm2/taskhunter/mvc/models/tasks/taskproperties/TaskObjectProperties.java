package ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties;

import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

import java.math.BigDecimal;

/**
 * This class holds Properties of type Object and offers public getter and setter methods
 * @author Agboola, Jeremiah (agboojer)
 */
public class TaskObjectProperties {
    private final SimpleObjectProperty<BigDecimal> taskId;
    private final SimpleObjectProperty<BigDecimal> taskPoints;
    private final SimpleObjectProperty<TaskTypes> taskCategory;

    public TaskObjectProperties(BigDecimal taskId,
                                BigDecimal taskPoints,
                                TaskTypes taskCategory) {
        this.taskId = new SimpleObjectProperty(taskId);
        this.taskPoints = new SimpleObjectProperty(taskPoints);
        this.taskCategory = new SimpleObjectProperty(taskCategory);
    }

    // the get methods
    public BigDecimal getTaskId() {
        return taskId.get();
    }

    public BigDecimal getTaskPoints() {
        return taskPoints.get();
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

    public void setTaskCategory(TaskTypes taskCategory) {
        this.taskCategory.set(taskCategory);
    }
}
