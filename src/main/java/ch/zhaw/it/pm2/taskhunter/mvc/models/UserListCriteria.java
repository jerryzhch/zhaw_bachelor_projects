package ch.zhaw.it.pm2.taskhunter.mvc.models;

import java.math.BigDecimal;
import java.util.List;

public class UserListCriterias {

    private final List<PrivilegeModel> privileges;
    private final List<BigDecimal> currentTasks;
    private final List<BigDecimal> organizations;

    public UserListCriterias(List<PrivilegeModel> privileges, List<BigDecimal> currentTasks, List<BigDecimal> organizations) {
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

    public List<BigDecimal> getOrganizations() {
        return organizations;
    }
}
