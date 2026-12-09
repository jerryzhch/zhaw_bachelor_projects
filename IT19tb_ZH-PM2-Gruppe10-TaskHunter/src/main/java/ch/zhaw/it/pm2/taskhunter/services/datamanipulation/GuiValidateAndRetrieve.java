package ch.zhaw.it.pm2.taskhunter.services.datamanipulation;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.models.organizations.OrganizationModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.OrganizationServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.TaskServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.UserServiceHandlerSubject;

public class GuiValidateAndRetrieve {
    private Map<BigDecimal, UserModel> mapOfAllUsers;
    private Map<BigDecimal, TaskModel> mapOfAllTasks;
    private String currentOrganizationKey;
    private OrganizationModel currentOrganizationModel;
    private final UserServiceHandlerSubject userServiceHandlerSubject;
    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject;
    private final TaskServiceHandlerSubject taskServiceHandlerSubject;

    public GuiValidateAndRetrieve(
            Map<BigDecimal, UserModel> mapOfAllUsers,
            Map<BigDecimal, TaskModel> mapOfAllTasks,
            UserServiceHandlerSubject userServiceHandlerSubject,
            OrganizationServiceHandlerSubject organizationServiceHandlerSubject,
            TaskServiceHandlerSubject taskServiceHandlerSubject
    ) {
        this.mapOfAllUsers = mapOfAllUsers;
        this.mapOfAllTasks = mapOfAllTasks;
        this.userServiceHandlerSubject = userServiceHandlerSubject;
        this.organizationServiceHandlerSubject = organizationServiceHandlerSubject;
        this.taskServiceHandlerSubject = taskServiceHandlerSubject;
    }

    /**
     * Validates the input provided in the GUI, during login
     *
     * @param username
     * @param password
     * @param orgKey
     * @return ok if it worked, error message otherwise
     */
    public String validateLoginEntries(String username, String password, String orgKey) {
        if (username.length() < 3) {
            return "Username too small";
        }
        if (password.length() < 8) {
            return "Password too small";
        }
        if (orgKey.length() < 4) {
            return "Organization name too small";
        }
        return "ok";
    }

    /**
     * Validates the input provided in the GUI
     *
     * @param newUserName
     * @param newUserPassword
     * @param newUserRole
     * @return ok if it worked, error message otherwise
     */
    public String validateUserCreationEntries(String newUserName, String newUserPassword, String newUserRole) {
        if (newUserName.length() < 3) {
            return "Username too small";
        }
        for (UserModel existingUser : mapOfAllUsers.values()) {
            if (newUserName.equals(existingUser.getUsername())) {
                return "Username is already taken. Choose another one please";
            }
        }
        if (newUserPassword.length() < 8) {
            return "Password too small";
        }
        if (newUserRole == null) {
            return "Please set role";
        }
        return "ok";
    }

    /**
     * Verifies the inputs from the GUI for creating tasks
     *
     * @param taskName
     * @param points
     * @param description
     * @param skills
     * @return ok if it works, error message if not
     */
    public String verifyInputsForTaskCreation(String taskName, String points, String description, String skills) {

        if (taskName == null || taskName.length() <= 0) {
            return "Title can not be null or empty";
        }

        try {
            int parsedInt = Integer.parseInt(points);
            if(parsedInt<0){
                return "Points cannot be negative.";
            }
        } catch (NumberFormatException e) {
            return "Points needs to be a number";
        }

        if (description == null || description.length() <= 0) {
            return "Description can not be null or empty";
        }

        if (description.length() > 100) {
            return "Description must be below 100 Characters";

        }

        if (skills == null) {
            return "Skills shouldn't be empty";
        }

        return "ok";
    }

    /**
     * Verifies if a user with this name exists
     *
     * @param username
     * @return if user exists
     */
    public boolean checkIfUserExistInGeneral(String username) {
        Map<BigDecimal, UserModel> users = getAllUsers();
        if (users.values().size() != 0) {
            for (UserModel user : users.values()) {
                if (user.getUsername().equals(username)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifies if a organization with this key exists
     *
     * @param orgMap
     * @param orgKey
     * @return if organiastion exists
     */
    public String checkIfOrgExist(Map<String, OrganizationModel> orgMap, String orgKey) {
        for (OrganizationModel org : orgMap.values()) {
            if (orgKey.equals(org.getOrganizationKey())) {
                this.currentOrganizationModel = org;
                return "ok";
            }
        }
        return "Organization key doesn't exist. Creating Organization and making the provided user credentials as admin";
    }

    /**
     * Checks if user is part of an organization
     *
     * @param orgKey
     * @param username
     * @return if user is part
     */
    public String checkIfUserBelongsToOrg(String orgKey, String username) {
        if (mapOfAllUsers.values().size() != 0) {
            for (UserModel user : mapOfAllUsers.values()) {
                if (user.getUsername().equals(username)) {
                    if (user.getOrganization().equals(orgKey)) {
                        return "ok";
                    }
                }
            }
        }
        return "User doesn't belong to organization " + orgKey;
    }

    /**
     * Checks if a project name exists
     *
     * @param projectName
     * @return if it exists
     */
    public boolean checkIfProjectNameExists(String projectName) {
        List<ProjectModel> currentProjectList = organizationServiceHandlerSubject.notifyObservers(currentOrganizationKey).getOrganizationProjectList();
        for (ProjectModel currentProject : currentProjectList) {
            if (currentProject.getProjectName().equals(projectName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the user Model form the username
     *
     * @param username
     * @return the user model
     */
    public UserModel getUserModelFromUsername(String username) {
        UserModel userFound = null;
        for (UserModel currentUserModel : mapOfAllUsers.values()) {
            if (currentUserModel.getUsername().equals(username)) {
                userFound = currentUserModel;
            }
        }
        return userFound;
    }

    /**
     * Gets the user Model form the username
     *
     * @return the user model
     */
    public List<UserModel> getAllUsersFromOneOrganization() {
        List<UserModel> usersInSameOrgList = new ArrayList<>();
        for (UserModel userModel : getAllUsers().values()) {
            if (userModel.getOrganization().equals(currentOrganizationKey)) {
                usersInSameOrgList.add(userModel);
            }
        }
        return usersInSameOrgList;
    }

    /**
     * Gets all tasks in this organization
     *
     * @return the list of tasks
     */
    public List<TaskModel> getAllTasksFromOneOrganization() {
        List<TaskModel> allTasksinSameOrgList = new ArrayList<>();
        for (TaskModel taskModel : getAllTask().values()) {
            if (taskModel.getTaskOrganizationKey().equals(currentOrganizationKey)) {
                allTasksinSameOrgList.add(taskModel);
            }
        }
        return allTasksinSameOrgList;
    }

    /**
     * Gets all tasks
     *
     * @return the map of task models
     */
    public Map<BigDecimal, TaskModel> getAllTask() {
        return taskServiceHandlerSubject.notifyObservers();
    }

    /**
     * Gets all organizations
     *
     * @return the map of organizations models
     */
    public Map<String, OrganizationModel> getAllOrgs() {
        return organizationServiceHandlerSubject.notifyObservers();
    }

    /**
     * Gets all users
     *
     * @return the map of users models
     */
    public Map<BigDecimal, UserModel> getAllUsers() {
        return userServiceHandlerSubject.notifyObservers();
    }


    public void setCurrentOrganizationKey(String currentOrganizationKey) {
        this.currentOrganizationKey = currentOrganizationKey;
    }

    public String getCurrentOrganizationKey() {
        return this.currentOrganizationKey;
    }

    public void setCurrentOrganizationModel(OrganizationModel currentOrganizationModel) {
        this.currentOrganizationModel = currentOrganizationModel;
    }

    public OrganizationModel getCurrentOrganizationModel() {
        return this.currentOrganizationModel;
    }

    /**
     * Gets list of all project managers in the organization
     *
     * @return list of all project manager names
     */
    public List<String> listOfAllProjectManagersWithinOrg() {
        List<String> userNames = new ArrayList<>();
        for (UserModel userModel : getAllUsers().values()) {
            if (currentOrganizationKey.equals(userModel.getOrganization()) &&
                    userModel.getRole().equals(RoleTypes.PROJECT_MANAGER.getText())) {
                userNames.add(userModel.getUsername());
            }
        }
        return userNames;
    }

    /**
     * internally updates the mapps
     */
    public void updateAllMaps() {
        this.mapOfAllUsers = getAllUsers();
        Map<String, OrganizationModel> mapOfAllOrgs = getAllOrgs();
        this.mapOfAllTasks = getAllTask();
    }

}
