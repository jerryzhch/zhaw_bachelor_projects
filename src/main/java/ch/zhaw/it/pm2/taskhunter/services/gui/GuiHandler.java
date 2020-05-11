package ch.zhaw.it.pm2.taskhunter.services.gui;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.mvc.models.*;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskListProperties;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskObjectProperties;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.taskproperties.TaskStringProperties;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.observers.OrganizationServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.ProjectServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.TaskServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.UserServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.LeaderboardHandler;
import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.PasswordEncryption;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.util.*; // TODO: CLEAN CODE!!
import java.util.logging.Logger;

public class GuiHandler {

    private String currentOrganizationKey = "";
    //TODO: Incorrect naming (should be currentUserName) and can also be retrieved over currentUserModel!
    private String currentUser;
    private UserModel currentUserModel;
    private OrganizationModel currentOrganizationModel;

    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject;
    private final UserServiceHandlerSubject userServiceHandlerSubject;
    private final ProjectServiceHandlerSubject projectServiceHandlerSubject;
    private final TaskServiceHandlerSubject taskServiceHandlerSubject;
    private Map<BigDecimal, UserModel> mapOfAllUsers;
    private Map<String, OrganizationModel> mapOfAllOrgs;
    private Map<BigDecimal, TaskModel> mapOfAllTasks;

    public static GuiController controller;
    private static final Logger logger = Logger.getLogger(GuiHandler.class.getName());

    public GuiHandler(OrganizationServiceHandlerSubject organizationServiceHandlerSubject, UserServiceHandlerSubject userServiceHandlerSubject, ProjectServiceHandlerSubject projectServiceHandlerSubject, TaskServiceHandlerSubject taskServiceHandlerSubject) {
        this.organizationServiceHandlerSubject = organizationServiceHandlerSubject;
        this.userServiceHandlerSubject = userServiceHandlerSubject;
        this.projectServiceHandlerSubject = projectServiceHandlerSubject;
        this.taskServiceHandlerSubject = taskServiceHandlerSubject;
        this.mapOfAllUsers = userServiceHandlerSubject.checkUser();
        this.mapOfAllOrgs = organizationServiceHandlerSubject.checkOrganization();
        this.mapOfAllTasks = taskServiceHandlerSubject.notifyObservers();
    }

    public static void setController(GuiController contr) {
        controller = contr;
    }

    public void setCurrentUserModel(UserModel user) {
        currentUserModel = user;
    }

    /**
     * Verifies the user credentials to know if he can enter
     *
     * @return whether the log-in worked, if not returns error message
     */
    public boolean login() {
        String orgKey = controller.orgKey.getText();
        String username = controller.username.getText().toLowerCase();
        String password = controller.password.getText();

        controller.newUserRole.setItems(FXCollections.observableArrayList("ADMIN", "PROJECT_MANAGER", "MEMBER"));

        //TODO: Make login
        if (checkLogin(orgKey, username, password)) {
            controller.initializeModel(currentUserModel);

            if (currentUserModel.getRoles().get(0).roleNameProperty().getValue().equals("MEMBER")) {
                controller.newUsersButton.setVisible(false);
                controller.newTasksButton.setVisible(false);
                controller.newProjectButton.setVisible(false);
            } else if (currentUserModel.getRoles().get(0).roleNameProperty().getValue().equals("PROJECT_MANAGER")) {
                controller.newUsersButton.setVisible(false);
                controller.newTasksButton.setVisible(true);
                controller.newProjectButton.setVisible(false);
            } else {
                controller.newUsersButton.setVisible(true);
                controller.newTasksButton.setVisible(true);
                controller.newProjectButton.setVisible(true);
            }

            showUsersOnLeaderboard();

            showUserSkill();

            List<TaskModel> allTasksInOrg = new ArrayList<>(getAllTasksFromOneOrganization());
            for (TaskModel taskModel : allTasksInOrg) {
                if (!taskModel.isTaskOccupied()) {
                    showTask(taskModel.getTaskId() + "", taskModel.getTaskName(), taskModel.getTaskPoints().intValue(), taskModel.getTaskDescription(), taskModel.getTaskProjectBelongingId(), taskModel.getTaskSkillRequirements(), taskModel.getTaskCategory());
                } else if (taskModel.getTaskOccupiedBy().equals(currentUser)) {
                    showTask(taskModel.getTaskId() + "", taskModel.getTaskName(), taskModel.getTaskPoints().intValue(), taskModel.getTaskDescription(), taskModel.getTaskProjectBelongingId(), taskModel.getTaskSkillRequirements(), taskModel.getTaskCategory());
                }
            }
            resetLoginFields();

            return true;
        }
        return false;
    }

    /**
     * Shows all projects in the dropdown menue
     */
    public void populateProjectList() {
        controller.newTaskProject.getItems().removeAll(0, controller.newTaskProject.getItems().size());

        ObservableList<ProjectModel> projectList = currentOrganizationModel.getOrganizationProjectList();

        ArrayList<String> nameList = new ArrayList<String>();
        for (ProjectModel mod : projectList) {
            nameList.add(mod.getProjectName());
        }

        controller.newTaskProject.setItems(FXCollections.observableArrayList(nameList));
    }


    /**
     * Takes input values from GUI and generates a task object to be stored on network
     * If values entered are not volalit shows eeror message on GUI
     */
    public void makeTask() {
        logger.info("User clicked on create task.");
        String title = controller.newTaskTitle.getText();
        String pointsString = controller.newTaskPoints.getText();
        String description = controller.newTaskDescription.getText();
        String projectname = (String) controller.newTaskProject.getValue();
        String skills = controller.newTaskSkills.getText();

        if (!checkIfProjectNameExists(projectname)) {
            controller.createTaskError.setText("Provided Project Name doesn't exist");
            return;
        }

        //TODO: Do this naming lake the rest of the validation methods
        String verify = verifyInputsForTaskCreation(title, pointsString, description, skills);

        if (verify.equals("ok")) {
            if (description.length() > 45) {
                description = description.substring(0, 45) + "- \n" + description.substring(45);
            }

            // Convert Points To Integer
            int points = Integer.parseInt(pointsString);
            // Split Skills String to List
            List<String> skillsList = new ArrayList<>(Arrays.asList(skills.trim().split(";;")));

            // Create required TaskModel Properties;
            TaskStringProperties taskStringProperties = new TaskStringProperties(title, description, "Accept", currentOrganizationKey, projectname, "");
            TaskObjectProperties taskObjectProperties = new TaskObjectProperties(new BigDecimal(getAllTask().size() + 1), new BigDecimal(Integer.parseInt(pointsString)), TaskTypes.TODO);
            TaskListProperties taskListProperties = new TaskListProperties(new ArrayList<>(), skillsList);
            SimpleBooleanProperty isOccupied = new SimpleBooleanProperty(false);

            // Create TaskModel
            TaskModel taskModel = new TaskModel(taskStringProperties, taskObjectProperties, taskListProperties, isOccupied);

            // Store TaskModel
            if (taskServiceHandlerSubject.notifyObservers(null, taskModel)) {
                showTask(Integer.toString(getAllTask().size()), title, points, description, projectname, taskModel.getTaskSkillRequirements(), TaskTypes.TODO);
                controller.createTaskError.setText("Successfully Created Task");
            }
            // TODO: Update ProjectList and Store
            // Update ProjectList

            resetTaskCreationFields();
        } else {
            controller.createTaskError.setText(verify);
        }
    }

    /**
     * Generates the JavaFX elements of the task object and adds it to the todo list
     *
     * @param title       title of the task
     * @param points      points value of the task
     * @param description description of the task
     */
    public void showTask(String id, String title, int points, String description, String project, List<String> skills, TaskTypes stage) {

        Pane newTask = new Pane();
        newTask.setPrefSize(300.0, 100.0);
        newTask.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
        newTask.getStyleClass().add("task");
        newTask.setId(id);

        Text titleText = new Text();
        newTask.getChildren().add(titleText);
        titleText.getStyleClass().add("large-text-tasks");
        titleText.setText(title);

        Text pointsText = new Text();
        newTask.getChildren().add(pointsText);
        pointsText.getStyleClass().add("large-text-tasks");
        pointsText.setText("POINTS: " + points);

        Text skillsTitle = new Text();
        newTask.getChildren().add(skillsTitle);
        skillsTitle.getStyleClass().add("small-text-tasks");
        skillsTitle.setText("Skills Needed:");

        Text skillsBody = new Text();
        newTask.getChildren().add(skillsBody);
        skillsBody.getStyleClass().add("small-text-tasks");
        String skillList = "";
        int count = 0;
        for (String skill : skills) {
            if (count < 2) {
                skillList = skillList + skill.trim() + "\n";
                count++;
            } else {
                skillList = skillList + " ...";
                break;
            }
        }
        skillsBody.setText(skillList);

        Text projectName = new Text();
        projectName.setText("Project:" + project);
        newTask.getChildren().add(projectName);
        projectName.getStyleClass().add("small-text-tasks");

        Text descriptionTitle = new Text();
        newTask.getChildren().add(descriptionTitle);
        descriptionTitle.setText("DESCRIPTION:");
        descriptionTitle.getStyleClass().add("small-text-tasks");

        Text descriptionBody = new Text();
        descriptionBody.setText(description);
        newTask.getChildren().add(descriptionBody);
        descriptionBody.getStyleClass().add("small-text-tasks");

        Button accept = new Button();
        newTask.getChildren().add(accept);
        accept.setId(id + "_button");
        accept.setText("ACCEPT");
        accept.setPrefSize(100, 20);
        accept.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
        accept.getStyleClass().add("button-task");
        accept.getStyleClass().add("small-text-tasks");

        titleText.setLayoutX(6);
        titleText.setLayoutY(13);

        pointsText.setLayoutX(150);
        pointsText.setLayoutY(13);

        skillsTitle.setLayoutX(150);
        skillsTitle.setLayoutY(25);

        skillsBody.setLayoutX(150);
        skillsBody.setLayoutY(40);

        projectName.setLayoutX(6);
        projectName.setLayoutY(25);

        descriptionTitle.setLayoutX(6);
        descriptionTitle.setLayoutY(40);

        descriptionBody.setLayoutX(6);
        descriptionBody.setLayoutY(51);

        accept.setLayoutX(100);
        accept.setLayoutY(70);

        if (stage.equals(TaskTypes.TODO)) {
            controller.toDoBox.getChildren().add(newTask);
            controller.toDoBox.setMinHeight(controller.toDoBox.getChildren().size() * 130.0);
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {
                            logger.info("User accepted task.");
                            moveToInProgress(newTask);
                        }
                    }
            );
        } else if ((stage.equals(TaskTypes.IN_PROGRESS))) {
            controller.inProgressBox.getChildren().add(newTask);
            controller.inProgressBox.setMinHeight(controller.inProgressBox.getChildren().size() * 130.0);
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {
                            logger.info("User closed task.");
                            moveToDone(newTask);
                        }
                    }
            );
            accept.setText("CLOSE");
        } else {
            controller.doneBox.getChildren().add(newTask);
            controller.inProgressBox.setMinHeight(controller.doneBox.getChildren().size() * 130.0);

            accept.setVisible(false);
        }
        newTask.setLayoutY(newTask.getLayoutY() + 10);
    }

    /**
     * removes all task elements
     */
    public void clearTasks() {
        controller.toDoBox.getChildren().clear();
        controller.inProgressBox.getChildren().clear();
        controller.doneBox.getChildren().clear();
    }

    /**
     * Takes the inputs form the GUI and generates a user objects, shows response in case of error
     */
    public void makeUser() {
        String username = controller.newUserName.getText();
        String password = controller.newUserPassword.getText();

        if (validateUserCreationEntries()) {
            createUser(username, password, currentOrganizationKey);
            showUsersOnLeaderboard();
        }
    }

    /**
     * Shows all projects in the dropdown menue
     */
    public void pupulateProjectManagerList() {
        controller.newProjectManager.getItems().removeAll(0, controller.newProjectManager.getItems().size());

        List<String> nameList = listOfAllProjectManagersWithinOrg();

        controller.newProjectManager.setItems(FXCollections.observableArrayList(nameList));
    }

    /**
     * Takes the inputs form the GUI and generates a user objects, shows response in case of error
     */
    public void makeProject() {
        logger.info("User clicked on create project.");
        String name = controller.newProjectName.getText();
        String description = controller.newProjectDescription.getText();
        String manager = (String) controller.newProjectManager.getValue();

        if (name == null || name.length() < 4) {
            controller.createProjectError.setText("Minimum 4 characters is required for Project name");
            return;
        }
        if (description == null || description.length() < 8) {
            controller.createProjectError.setText("Minimum 8 characters is required for Description");
            return;
        }
        if (manager == null || description.length() < 8) {
            controller.createProjectError.setText("Set a project manager");
            return;
        }

        ProjectModel newProjectModel = new ProjectModel(name, description, currentOrganizationKey, manager, new BigDecimal(123456), new ArrayList<>());

        //TODO: replace with ServiceHandler
        new GenericApi(new FileIO(), "res/projects").post(FxGson.create().toJson(newProjectModel));

        // update Projectlist to organization
        List<ProjectModel> updatedProjectlist = currentOrganizationModel.getOrganizationProjectList();
        updatedProjectlist.add(newProjectModel);
        currentOrganizationModel.setOrganizationProjectList(FXCollections.observableList(updatedProjectlist));

        // Store Update of OrganizationModel
        organizationServiceHandlerSubject.notifyObservers(currentOrganizationKey, currentOrganizationModel);

        controller.createProjectError.setText("Successfully Created Project");
    }

    /**
     * Adds a skill to the list of skills in the profile section
     */
    public void showUserSkill() {
        //clear profileSkills first
        List<Node> children = controller.profileSkills.getChildren();
        controller.profileSkills.getChildren().remove(1, children.size());

        List<String> skillList = currentUserModel.getSkills();
        for (String skillName : skillList) {
            Text skill = new Text();
            controller.profileSkills.getChildren().add(skill);
            skill.getStyleClass().add("large-text-tasks");
            skill.setText(skillName);
        }
    }

    /**
     * Sets the wallet balances in the profiel section
     * Currently only poitns are supported
     */
    public void showUserWallet(int points) {
        controller.profilePoints.setText("" + points);

    }

    /**
     * Creates the JavaFX elements of a new leaderbord entry and adds it to the leaderboard list
     *
     */
    public void showUsersOnLeaderboard() {
        //clear leaderboard first
        List<Node> children = controller.leaderboard.getChildren();
        controller.leaderboard.getChildren().remove(1, children.size());

        List<UserModel> userList = LeaderboardHandler.sortUserList(getAllUsersFromOneOrganization());

        for (UserModel user : userList) {
            HBox userGuiReference = new HBox();
            userGuiReference.setPrefSize(100.0, 30.0);
            userGuiReference.setMinSize(100.0, 30.0);
            userGuiReference.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
            userGuiReference.getStyleClass().add("task-list");

            Pane emptyPane = new Pane();
            emptyPane.setPrefSize(90, 20.0);
            userGuiReference.getChildren().add(emptyPane);

            Pane namePane = new Pane();
            namePane.setPrefSize(450, 20.0);
            Text nameText = new Text();
            nameText.setText(user.getUsername());
            namePane.getChildren().add(nameText);
            userGuiReference.getChildren().add(namePane);
            nameText.getStyleClass().add("large-text-tasks");

            Pane rolePane = new Pane();
            rolePane.setPrefSize(360, 20.0);
            Text roleText = new Text();
            roleText.setText(user.getRoles().get(0).roleNameProperty().getValue());
            rolePane.getChildren().add(roleText);
            userGuiReference.getChildren().add(rolePane);
            roleText.getStyleClass().add("large-text-tasks");

            Pane pointPane = new Pane();
            pointPane.setPrefSize(300, 20.0);
            Text pointsText = new Text();
            pointsText.setText("" + user.getExperiencePoints());
            pointPane.getChildren().add(pointsText);
            userGuiReference.getChildren().add(pointPane);
            pointsText.getStyleClass().add("large-text-tasks");

            controller.leaderboard.getChildren().add(userGuiReference);
        }

    }

    private boolean checkLogin(String orgKey, String username, String password) {
        if (validateLoginEntries()) {
            String passwordHash = PasswordEncryption.encryptPassword(password);

            //TODO: duplicate code 471 - 474 and 503 - 506
            if (mapOfAllOrgs.size() == 0) {
                // create new org and user
                createOrganizationAndStore(orgKey);
                setCurrentUserModel(createUser(username, password, orgKey));
                return true;
            }
            if (checkIfOrgExist(mapOfAllOrgs, orgKey)) {
                this.currentOrganizationKey = orgKey;
                if (checkIfUserExists(username)) {
                    if (checkIfUserBelongsToOrg(orgKey, username)) {
                        if (passwordHash.equals(getUserModelFromUsername(username).getPasswordHash())) {
                            setCurrentUserModel(getUserModelFromUsername(username));
                            this.currentUser = username;
                            return true;
                        }
                        controller.loginError.setText("Wrong Password");
                        return false;
                    }
                    controller.loginError.setText("This user doesn't belong to this organization");
                    return false; // user doesn't belong in this org
                }
                // there is already an admin in this org, no login allowed
                controller.loginError.setText("This user hasn't been created and  doesn't belong to this organization");
                return false;
            } else if (checkIfUserExistsInGeneral(username)) {
                // create org
                createOrganizationAndStore(orgKey);

                // set user as admin in new org
                setUserRole(orgKey, username);
                setCurrentUserModel(getUserModelFromUsername(username));
                return true;
            } else {
                // create user and org
                createOrganizationAndStore(orgKey);
                setCurrentUserModel(createUser(username, password, orgKey));
                return true;
            }
        }
        return false;
    }

    private boolean validateLoginEntries() {
        if (controller.username.getText().length() < 3) {
            controller.username.setText("");
            controller.loginError.setText("Username too small");
            return false;
        }
        if (controller.password.getText().length() < 8) {
            controller.password.setText("");
            controller.loginError.setText("Password too small");
            return false;
        }
        if (controller.orgKey.getText().length() < 4) {
            controller.orgKey.setText("");
            controller.loginError.setText("Organization name too small");
            return false;
        }
        return true;
    }

    private boolean validateUserCreationEntries() {
        if (controller.newUserName.getText().length() < 3) {
            controller.newUserName.setText("");
            controller.createUserError.setText("Username too small");
            return false;
        }
        for (UserModel existingUser : mapOfAllUsers.values()) {
            if (controller.newUserName.getText().equals(existingUser.getUsername())) {
                controller.createUserError.setText("Username is already taken. Choose another one please");
                return false;
            }
        }
        if (controller.newUserPassword.getText().length() < 8) {
            controller.newUserPassword.setText("");
            controller.createUserError.setText("Password too small");
            return false;
        }
        if (controller.newUserRole.getValue() == null) {
            controller.createUserError.setText("Please set role");
            return false;
        }
        return true;
    }

    private boolean checkIfUserExistsInGeneral(String username) {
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

    private boolean checkIfOrgExist(Map<String, OrganizationModel> orgMap, String orgKey) {
        for (OrganizationModel org : orgMap.values()) {
            if (orgKey.equals(org.getOrganizationKey())) {
                this.currentOrganizationModel = org;
                return true;
            }
        }
        controller.loginError.setText("Organization key doesn't exist. Creating Organization and making the provided " +
                "user credentials as admin");
        return false;
    }

    private boolean checkIfUserExists(String username) {
        if (mapOfAllUsers.values().size() != 0) {
            for (UserModel user : mapOfAllUsers.values()) {
                if (user.getUsername().equals(username)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkIfUserBelongsToOrg(String orgKey, String username) {
        if (mapOfAllUsers.values().size() != 0) {
            for (UserModel user : mapOfAllUsers.values()) {
                if (user.getUsername().equals(username)) {
                    for (String belongingOrg : user.getOrganizations()) {
                        if (belongingOrg.equals(orgKey)) {
                            return true;
                        }
                    }
                }
            }
        }
        controller.loginError.setText("User doesn't belong to organisation " + orgKey);
        return false;
    }

    private UserModel getUserModelFromUsername(String username) {
        UserModel userFound = null;
        for (UserModel currentUserModel : mapOfAllUsers.values()) {
            if (currentUserModel.getUsername().equals(username)) {
                userFound = currentUserModel;
            }
        }
        return userFound;
    }

    private void setUserRole(String orgKey, String username) {
        for (UserModel user : mapOfAllUsers.values()) {
            if (user.getUsername().equals(username)) {
                List<RoleModel> currentUserRoles = user.getRoles();
                currentUserRoles.add(new RoleModel(orgKey, RoleTypes.ADMIN.getText()));
                user.setRolesList(currentUserRoles);
                // TODO: UserModel update in JSON, when existing creates new Org
            }
        }

    }

    private void updateAllMaps() {
        this.mapOfAllUsers = getAllUsers();
        this.mapOfAllOrgs = getAllOrgs();
        this.mapOfAllTasks = getAllTask();
    }

    private Map<BigDecimal, UserModel> getAllUsers() {
        return userServiceHandlerSubject.checkUser();
    }

    private List<UserModel> getAllUsersFromOneOrganization() {
        List<UserModel> usersInSameOrgList = new ArrayList<>();
        for (UserModel userModel : getAllUsers().values()) {
            for (String org : userModel.getOrganizations()) {
                if (org.equals(currentOrganizationKey)) {
                    usersInSameOrgList.add(userModel);
                }
            }
        }
        return usersInSameOrgList;
    }

    private List<TaskModel> getAllTasksFromOneOrganization() {
        List<TaskModel> allTasksinSameOrgList = new ArrayList<>();
        for (TaskModel taskModel : getAllTask().values()) {
            if (taskModel.getTaskOrganisationKey().equals(currentOrganizationKey)) {
                allTasksinSameOrgList.add(taskModel);
            }
        }
        return allTasksinSameOrgList;
    }

    private Map<BigDecimal, TaskModel> getAllTask() {
        return taskServiceHandlerSubject.notifyObservers();
    }

    private Map<String, OrganizationModel> getAllOrgs() {
        return organizationServiceHandlerSubject.checkOrganization();
    }

    private UserModel createUser(String username, String password, String orgKey) {
        logger.info("User clicked on create user.");
        BigDecimal newId = new BigDecimal(mapOfAllUsers.size() + 1);

        List<BalanceModel> newBalanceModel = List.of(new BalanceModel(newId, BalanceType.CASH, new BigDecimal(0)), new BalanceModel(newId, BalanceType.BITCOIN, new BigDecimal(0)));

        List<RoleModel> newRoleList = new ArrayList<>();
        String userRole = (String) controller.newUserRole.getValue();
        if (!(userRole == null)) {
            newRoleList.add(new RoleModel(orgKey, ((String) controller.newUserRole.getValue()).toUpperCase()));
        } else {
            newRoleList.add(new RoleModel(orgKey, RoleTypes.ADMIN.getText()));
        }

        List<String> newSkillsList;
        String skills = controller.newUserSkills.getText();
        if (!(skills == null)) {
            newSkillsList = new ArrayList<>(Arrays.asList(skills.trim().split(";;")));
        } else {
            newSkillsList = new ArrayList<>();
        }

        List<String> newOrganizationList = new ArrayList<>();
        newOrganizationList.add(orgKey);


        //TODO: User does not need an address (privacy)!
        UserListProperties userListProperties = new UserListProperties(new UserListCriteria(newRoleList, new ArrayList<>(), newOrganizationList, newSkillsList));
        UserObjectProperties userObjectProperties = new UserObjectProperties(newId, new BigDecimal(0), new WalletModel(newId, newBalanceModel), new AddressModel(newId, "", "", "", "", ""));
        UserStringProperties userStringProperties = new UserStringProperties(new UserStringCriteria(username.toLowerCase(), "", "", "", "", password));


        //TODO: This is not good. What if there is an error in the creation of the user model? Than the user won't get a message in the gui
        UserModel newUserModel = new UserModel(userStringProperties, userObjectProperties, userListProperties);

        if (userServiceHandlerSubject.createUser(newUserModel)) {
            controller.createUserError.setText("User created successfully");
            resetUserCreationFields();
        } else {
            controller.createUserError.setText("Could not create user");
        }
        updateAllMaps(); // necessary since res folder changes dynamically
        return newUserModel;
    }

    private void createOrganizationAndStore(String orgKey) {
        BigDecimal newId = new BigDecimal(mapOfAllOrgs.size() + 1);
        AddressModel address = new AddressModel(newId, "", "", "", "", "");

        OrganizationModel newOrganizationModel = new OrganizationModel(newId, orgKey, "", address, new ArrayList<>());
        this.currentOrganizationKey = orgKey;
        this.currentOrganizationModel = newOrganizationModel;

        if (organizationServiceHandlerSubject.createOrganization(newOrganizationModel)) {
            controller.createUserError.setText("Successfully Organization");
        } else {
            controller.createUserError.setText("Could not create Organization");
        }
        updateAllMaps();
    }

    private String verifyInputsForTaskCreation(String taskName, String points, String description, String skills) {

        if (taskName == null || taskName.length() <= 0) {
            return "Title can not be null or empty";
        }

        try {
            Integer.parseInt(points);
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

    //TODO: Duplicate in moveToInProgress and moveToDone
    private void moveToInProgress(Pane taskGuiReference) {
        BigDecimal taskId = new BigDecimal(taskGuiReference.getId());
        TaskModel task = taskServiceHandlerSubject.notifyObservers(taskId);

        //TODO: If task or currentUserModel are null we need an error handling here
        if (task != null) {
            task.setTaskOccupied(true);
            task.setTaskOccupiedBy(currentUserModel.getUsername());
            task.setTaskCategory(TaskTypes.IN_PROGRESS);
            task.setTaskActionButtonText("CLOSE");
            if (taskServiceHandlerSubject.notifyObservers(taskId, task)) {
                //TODO: Logger here that update of task was successful
            }
        }

        if (currentUserModel != null) {
            currentUserModel.getCurrentTasks().add(taskId);
            if (userServiceHandlerSubject.notifyObservers(currentUserModel.getUserId(), currentUserModel)) {
                //TODO: Logger here that update of user was successful
            }
        }

        controller.toDoBox.getChildren().remove(taskGuiReference);
        controller.inProgressBox.getChildren().add(taskGuiReference);

        Button button = (Button) taskGuiReference.lookup("#" + taskGuiReference.getId() + "_button");
        button.setOnMouseClicked(
                new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent e) {
                        moveToDone(taskGuiReference);
                    }
                }
        );
        //TODO: Maybe use setTaskActionButtonText of taskModel here?
        button.setText("CLOSE");
    }

    private void moveToDone(Pane taskGuiReference) {

        BigDecimal taskId = new BigDecimal(taskGuiReference.getId());
        TaskModel task = taskServiceHandlerSubject.notifyObservers(taskId);

        if (task != null) {
            task.setTaskOccupied(false);
            task.setTaskOccupiedBy("");
            task.setTaskCategory(TaskTypes.DONE);
            task.setTaskActionButtonText("DONE");
            if (taskServiceHandlerSubject.notifyObservers(taskId, task)) {
                //TODO: Logger here that update of task was successful
            }
        }

        if (currentUserModel != null) {
            Iterator<BigDecimal> taskIterator = currentUserModel.getCurrentTasks().iterator();
            while (taskIterator.hasNext()) {
                BigDecimal id = taskIterator.next();
                if (taskId.equals(id)) {
                    taskIterator.remove();
                    break;
                }
            }
            BigDecimal experiencePoints = currentUserModel.getExperiencePoints();
            currentUserModel.setExperiencePoints(currentUserModel.getExperiencePoints().add(task.getTaskPoints()));
            if (userServiceHandlerSubject.notifyObservers(currentUserModel.getUserId(), currentUserModel)) {
                //TODO: Logger here that update of user was successful
            }
        }

        controller.inProgressBox.getChildren().remove(taskGuiReference);
        controller.doneBox.getChildren().add(taskGuiReference);

        Button button = (Button) taskGuiReference.lookup("#" + taskGuiReference.getId() + "_button");
        button.setVisible(false);

        showUsersOnLeaderboard();
    }

    private boolean checkIfProjectNameExists(String projectName) {
        List<ProjectModel> currentProjectList = organizationServiceHandlerSubject.notifyObservers(currentOrganizationKey).getOrganizationProjectList();
        for (ProjectModel currentProject : currentProjectList) {
            if (currentProject.getProjectName().equals(projectName)) {
                return true;
            }
        }
        return false;
    }

    private void resetLoginFields() {
        controller.orgKey.setText("");
        controller.username.setText("");
        controller.password.setText("");
    }

    private void resetUserCreationFields() {
        controller.newUserName.setText("");
        controller.newUserSkills.setText("");
        controller.newUserPassword.setText("");
        controller.newUserRole.setValue(null);
    }

    private void resetTaskCreationFields() {
        controller.newTaskTitle.setText("");
        controller.newTaskPoints.setText("");
        controller.newTaskDescription.setText("");
        controller.newTaskSkills.setText("");
        // controller.newTaskProject.setText(null);
    }

    private List<String> listOfAllProjectManagersWithinOrg() {
        List<String> userNames = new ArrayList<>();
        loop1:
        for (UserModel userModel : getAllUsers().values()) {
            loop2:
            for (RoleModel roleModelOfUser : userModel.getRoles()) {
                if (currentOrganizationKey.equals(roleModelOfUser.getOrganizationKey()) &&
                        roleModelOfUser.getRoleName().equals(RoleTypes.PROJECT_MANAGER.getText())) {
                    userNames.add(userModel.getUsername());
                    break loop2;
                }
            }
        }
        return userNames;
    }
}