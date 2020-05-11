package ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias;

import java.math.BigDecimal;
import java.util.List;

/**
 * UserListCriteria object to bundle all the List type user informations.
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class UserListCriteria {

    private final List<BigDecimal> currentTasks;
    private final List<String> skills;

    public UserListCriteria(List<BigDecimal> currentTasks, List<String> skills) {
        this.currentTasks = currentTasks;
        this.skills = skills;
    }

    public List<BigDecimal> getCurrentTasks() {
        return currentTasks;
    }

    public List<String> getSkills() {
        return skills;
    }
}
