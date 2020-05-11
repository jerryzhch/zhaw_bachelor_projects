package ch.zhaw.it.pm2.taskhunter.mvc.models.users.userproperties;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias.UserListCriteria;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.List;

/**
 * UserListProperties class to bundle all the SimpleListProperty types from the user.
 *
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserListProperties {

    private final SimpleListProperty<BigDecimal> currentTasks;
    private final SimpleListProperty<String> skills;

    public UserListProperties(UserListCriteria userListCriteria) {
        this.currentTasks = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getCurrentTasks()));
        this.skills = new SimpleListProperty<>(FXCollections.observableArrayList(userListCriteria.getSkills()));
    }

    /*
     * The getter methods.
     * */
    public ObservableList<BigDecimal> getCurrentTasks() {
        return currentTasks.get();
    }

    public ObservableList<String> getSkills() {
        return skills.get();
    }

    /*
     * The properties.
     * */
    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return currentTasks;
    }

    public SimpleListProperty<String> skillsProperty() {
        return skills;
    }

    /*
     * The setter methods.
     * */
    public void setSkills(List<String> skills) {
        this.skills.set((FXCollections.observableArrayList(skills)));
    }

    public void setCurrentTasks(ObservableList<BigDecimal> currentTasks) {
        this.currentTasks.set(currentTasks);
    }
}
