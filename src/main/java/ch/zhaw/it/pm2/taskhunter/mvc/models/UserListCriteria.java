package ch.zhaw.it.pm2.taskhunter.mvc.models;

import java.math.BigDecimal;
import java.util.List;


/**
 * UserListCriteria object to bundle all the List type user informations.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserListCriteria {

    private final List<PrivilegeModel> privileges;
    private final List<BigDecimal> currentTasks;
    private final List<String> organizations;

    public UserListCriteria(List<PrivilegeModel> privileges, List<BigDecimal> currentTasks, List<String> organizations) {
        this.privileges = privileges;
        this.currentTasks = currentTasks;
        this.organizations = organizations;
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
}
