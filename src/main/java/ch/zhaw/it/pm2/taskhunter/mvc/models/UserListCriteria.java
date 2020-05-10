package ch.zhaw.it.pm2.taskhunter.mvc.models;

import java.math.BigDecimal;
import java.util.List;


/**
 * UserListCriteria object to bundle all the List type user informations.
 *
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserListCriteria {

    private final List<PrivilegeModel> privileges;
    private final List<BigDecimal> currentTasks;
    private final List<String> organizations;
    private final List<String> skills;

    public UserListCriteria(List<PrivilegeModel> privileges, List<BigDecimal> currentTasks, List<String> organizations, List<String> skills) {
        this.privileges = privileges;
        this.currentTasks = currentTasks;
        this.organizations = organizations;
        this.skills = skills;
    }

    public List<PrivilegeModel> getPrivileges() {
        return privileges;
    }

    public List<BigDecimal> getCurrentTasks() {
        return currentTasks;
    }

    public List<String> getOrganizations() {
        return organizations;
    }

    public List<String> getSkills() { return skills; }
}
