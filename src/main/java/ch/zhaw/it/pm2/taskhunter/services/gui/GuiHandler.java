package ch.zhaw.it.pm2.taskhunter.services.gui;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.mvc.models.*;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.OrganizationServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.TaskServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.UserServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.PasswordEncryption;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class GuiHandler {

    private String currentOrganization;
    private String currentUser;

    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject;
    private final UserServiceHandlerSubject userServiceHandlerSubject;
    private final TaskServiceHandlerSubject taskServiceHandlerSubject;
    private Map<BigDecimal, UserModel> mapOfAllUsers;
    private Map<String, OrganizationModel> mapOfAllOrgs;
    private Map<BigDecimal, TaskModel> mapOfAllTasks;

    public static GuiController controller;

    private static UserModel currentUserModel; // TODO: why static??

    public GuiHandler(OrganizationServiceHandlerSubject organizationServiceHandlerSubject, UserServiceHandlerSubject userServiceHandlerSubject, TaskServiceHandlerSubject taskServiceHandlerSubject) {
        this.organizationServiceHandlerSubject = organizationServiceHandlerSubject;
        this.userServiceHandlerSubject = userServiceHandlerSubject;
        this.taskServiceHandlerSubject = taskServiceHandlerSubject;
        this.mapOfAllUsers = userServiceHandlerSubject.checkUser();
        this.mapOfAllOrgs = organizationServiceHandlerSubject.checkOrganization();
        this.mapOfAllTasks = taskServiceHandlerSubject.notifyObservers();
    }

    public static void setController(GuiController contr) {
        controller = contr;
    }

    public static void setCurrentUserModel(UserModel user) {
        currentUserModel = user;
    }

    /**
     * Verifies the user credentials to know if he can enter
     *
     * @return whether the log-in worked, if not returns error message
     */
    public boolean login() {
        String org_key = controller.org_key.getText();
        String username = controller.username.getText();
        String password = controller.password.getText();

        //TODO: Make login
        if (checkLogin(org_key, username, password)) {
            controller.initializeModel(currentUserModel);
                /*
                
                List<UserModel> userList = LeaderboardHandler.sortUserList(null);

                //TODO: set user role 
                for (UserModel user : userList){
                    showUserOnLeaderboard(user.getUsername(), user.getFirstName(), "" + user.getExperiencePoints());
                }


                //TODO: get real task list
                List<TaskModel> taskList = null;
                
                //TODO: set user role 
                for (TaskModel task : taskList){
                    if (task.getTaskOrganisationKey().equals(currentOrganization)){
                        showTask(task.getTaskName(), Integer.parseInt("" +task.getTaskPoints()), task.getTaskDescription(), "" + task.getTaskCategory());
                
                    }
                }
            */

            return true;
        }
        return false;
    }

    /**
     * Takes input values from GUI and generates a task object to be stored on network
     * If values entered are not volalit shows eeror message on GUI
     */
    public void makeTask() {
        String title = controller.new_task_title.getText();
        String pointsString = controller.new_task_points.getText();
        String description = controller.new_task_description.getText();
        String project = controller.new_task_project.getText();
        String skills = controller.new_task_skills.getText();

        String verify = verifyInputs(title, pointsString, description, skills);

        if (verify.equals("ok")) {
            if (description.length() > 45) {
                description = description.substring(0, 45) + "- \n" + description.substring(45);
            }

            // Convert Points To Integer
            int points = Integer.parseInt(pointsString);
            // Split Skills String to List
            List<String> skillsList = new ArrayList<>(Arrays.asList(skills.trim().split(";;")));

            // Create required TaskModel Properties;
//            TaskStringProperties taskStringProperties = new TaskStringProperties(title, description, "Accept", currentOrganization, null, "");
//            TaskObjectProperties taskObjectProperties = new TaskObjectProperties(new BigDecimal(tasksApi.get().size() + 1), new BigDecimal(Integer.parseInt(pointsString)), TaskTypes.TODO);
//            TaskListProperties taskListProperties = new TaskListProperties(new ArrayList<>(), skillsList);
//            SimpleBooleanProperty isOccupied = new SimpleBooleanProperty(false);

            // Create TaskModel
//            TaskModel taskModel = new TaskModel(taskStringProperties, taskObjectProperties, taskListProperties, isOccupied);

            // Store TaskModel
//            taskServiceHandler.post(taskModel);

//            showTask("" + taskModel.getTaskId(), title, points, description, project, "TODO");

            controller.create_task_error.setText("Successfully Created Task");

        } else {
            controller.create_task_error.setText(verify);
        }

    }

    /**
     * Generates the JavaFX elements of the task object and adds it to the todo list
     *
     * @param title       title of the task
     * @param points      poitn value of the task
     * @param description description of the task
     */
    public void showTask(String id, String title, int points, String description, String project, String stage) {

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

        projectName.setLayoutX(6);
        projectName.setLayoutY(25);

        descriptionTitle.setLayoutX(6);
        descriptionTitle.setLayoutY(32);

        descriptionBody.setLayoutX(6);
        descriptionBody.setLayoutY(43);

        accept.setLayoutX(100);
        accept.setLayoutY(70);

        if (stage.equals("TODO")) {
            controller.toDoBox.getChildren().add(newTask);
            controller.toDoBox.setMinHeight(controller.toDoBox.getChildren().size() * 130.0);
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {
                            moveToInProgress(newTask);
//                            GenericApi taskApi = new GenericApi("res/tasks");
//                            TaskServiceHandler taskServiceHandler = new TaskServiceHandler(taskApi);
//                            TaskModel taskModel = taskServiceHandler.get(new BigDecimal(newTask.getId()));
//                            taskModel.setTaskOccupied(true);
//                            taskModel.setTaskOccupiedBy(userModel.getUsername());
//                            taskModel.setTaskCategory(TaskTypes.IN_PROGRESS);
//                            taskServiceHandler.put(taskModel);
                        }
                    }
            );
        } else if ((stage.equals("INPROGRESS"))) {
            controller.inProgressBox.getChildren().add(newTask);
            controller.inProgressBox.setMinHeight(controller.inProgressBox.getChildren().size() * 130.0);
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {

                            moveToDone(newTask);

//                            GenericApi taskApi = new GenericApi("res/tasks");
//                            TaskServiceHandler taskServiceHandler = new TaskServiceHandler(taskApi);
//                            TaskModel taskModel = taskServiceHandler.get(new BigDecimal(newTask.getId()));
//                            taskModel.setTaskCategory(TaskTypes.DONE);
//                            taskServiceHandler.put(taskModel);
//
//                            int newBalance = Integer.parseInt("" + userModel.getExperiencePoints()) + points;
//                            GenericApi userApi = new GenericApi("res/users");
//                            UserServiceHandler userServiceHandler = new UserServiceHandler(userApi);
//                            userModel.setExperiencePoints(new BigDecimal(newBalance));
//                            userServiceHandler.put(userModel);

                        }
                    }
            );
            accept.setText("CLOSE");
        } else {

            controller.doneBox.getChildren().add(newTask);
            controller.inProgressBox.setMinHeight(controller.doneBox.getChildren().size() * 130.0);
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {
//                            moveToInProgress(newTask);
//                            GenericApi taskApi = new GenericApi("res/tasks");
//                            TaskServiceHandler taskServiceHandler = new TaskServiceHandler(taskApi);
//                            TaskModel taskModel = taskServiceHandler.get(new BigDecimal(newTask.getId()));
//                            taskModel.setTaskCategory(TaskTypes.IN_PROGRESS);
//                            taskServiceHandler.put(taskModel);
                        }

                    }
            );
            accept.setText("REOPEN");
        }
        newTask.setLayoutY(newTask.getLayoutY() + 10);
    }

    /**
     * Takes the inputs form the GUI and generates a user objects, shows response in case of error
     */
    public void makeUser() {
        String name = controller.new_user_name.getText();
        String role = controller.new_user_role.getText();
        String skills = controller.new_user_skills.getText();
        String password = controller.new_user_password.getText();

        if (name == null || name.length() < 4) {
            controller.create_user_error.setText("Minimum 4 characters is required for Username");
            return;
        }
        if (password == null || password.length() < 8) {
            controller.create_user_error.setText("Minimum 8 characters is required for Password");
            return;
        }

        //TODO: Maybe we need to pass role and skills here later
        createUser(name, password, currentOrganization);
    }

    /**
     * Takes the inputs form the GUI and generates a user objects, shows response in case of error
     */
    public void makeProject() {
        String name = controller.new_project_name.getText();
        String description = controller.new_project_description.getText();

        //TODO: create user model
        UserModel newProjectModel = null;

        controller.create_user_error.setText("Succesfully Created Project");
    }

    /**
     * Adds a skill to the list of skills in the profile section
     */
    public void showUserSkill(String skillName) {
        Text skill = new Text();
        controller.profile_skills.getChildren().add(skill);
        skill.getStyleClass().add("large-text-tasks");
        skill.setText(skillName);
    }

    /**
     * Sets the wallet balances in the profiel section
     * Currently only poitns are supported
     */
    public void showUserWallet(int points) {
        controller.profile_points.setText("" + points);

    }

    /**
     * Creates the JavaFX elements of a new leaderbord entry and adds it to the leaderboard list
     *
     * @param name   name of the user
     * @param role   role of the user
     * @param points how many points teh user has
     */
    public void showUserOnLeaderboard(String name, String role, String points) {

        HBox user = new HBox();
        user.setPrefSize(100.0, 30.0);
        user.setMinSize(100.0, 30.0);
        user.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
        user.getStyleClass().add("task-list");

        Pane emptyPane = new Pane();
        emptyPane.setPrefSize(90, 20.0);
        user.getChildren().add(emptyPane);

        Pane namePane = new Pane();
        namePane.setPrefSize(450, 20.0);
        Text nameText = new Text();
        nameText.setText("NAME");
        namePane.getChildren().add(nameText);
        user.getChildren().add(namePane);
        nameText.getStyleClass().add("large-text-tasks");

        Pane rolePane = new Pane();
        rolePane.setPrefSize(360, 20.0);
        Text roleText = new Text();
        roleText.setText("ROLE");
        rolePane.getChildren().add(roleText);
        user.getChildren().add(rolePane);
        roleText.getStyleClass().add("large-text-tasks");

        Pane pointPane = new Pane();
        pointPane.setPrefSize(300, 20.0);
        Text pointsText = new Text();
        pointsText.setText("POINTS");
        pointPane.getChildren().add(pointsText);
        user.getChildren().add(pointPane);
        pointsText.getStyleClass().add("large-text-tasks");

        controller.leaderboard.getChildren().add(user);

    }

    private boolean checkLogin(String org_key, String username, String password) {
        if (validateLoginEntries(org_key, username, password)) {
            String passwordHash = PasswordEncryption.encryptPassword(password);
            if (mapOfAllOrgs.size() == 0) {
                // create new org and user
                createOrganizationAndStore(org_key);
                setCurrentUserModel(createUser(username, password, org_key));

                return true;
            }
            if (checkIfOrgExist(mapOfAllOrgs, org_key)) {
                this.currentOrganization = org_key;
                if (checkIfUserExists(username)) {
                    if (checkIfUserBelongsToOrg(org_key, username)) {
                        if (passwordHash.equals(getUserModelFromUsername(username).getPasswordHash())) {
                            setCurrentUserModel(getUserModelFromUsername(username));
                            this.currentUser = username;
                            return true;
                        }
                        controller.login_error.setText("Wrong Password");
                        return false;
                    }
                    controller.login_error.setText("This user doesn't belong to this organization");
                    return false; // user doesn't belong in this org
                }
                // there is already an admin in this org, no login allowed
                controller.login_error.setText("This user hasn't been created and  doesn't belong to this organization");
                return false;
            } else if (checkIfUserExistsInGeneral(username)) {
                // create org
                createOrganizationAndStore(org_key);

                // set user as admin in new org
                setUserRole(org_key, username);
                setCurrentUserModel(getUserModelFromUsername(username));
                return true;
            } else {
                // create user and org
                createOrganizationAndStore(org_key);
                setCurrentUserModel(createUser(username, password, org_key));
                return true;
            }
        }
        return false;
    }

    private boolean validateLoginEntries(String org_key, String username, String password) {
        if (username.length() < 4) {
            // username to small
            controller.username.setText("");
            controller.login_error.setText("Username too small");
            return false;
        }
        if (password.length() < 8) {
            // password to small
            controller.password.setText("");
            controller.login_error.setText("Password too small");
            return false;
        }
        if (org_key.length() < 4) {
            controller.org_key.setText("");
            controller.login_error.setText("Organization name too small");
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

    private boolean checkIfOrgExist(Map<String, OrganizationModel> orgMap, String org_key) {
        for (OrganizationModel org : orgMap.values()) {
            if (org_key.equals(org.getOrganizationKey())) {
                return true;
            }
        }
        controller.login_error.setText("Organization key doesn't exist. Creating Organization and making the provided " +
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

    private boolean checkIfUserBelongsToOrg(String org_key, String username) {
        if (mapOfAllUsers.values().size() != 0) {
            for (UserModel user : mapOfAllUsers.values()) {
                if (user.getUsername().equals(username)) {
                    for (String belongingOrg : user.getOrganizations()) {
                        if (belongingOrg.equals(org_key)) {
                            return true;
                        }
                    }
                }
            }
        }
        controller.login_error.setText("User doesn't belong to organisation " + org_key);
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

    private void setUserRole(String org_key, String username) {
        for (UserModel user : mapOfAllUsers.values()) {
            if (user.getUsername().equals(username)) {
                List<PrivilegeModel> currentUserPrivileges = user.getPrivileges();
                currentUserPrivileges.add(new PrivilegeModel(org_key, RoleTypes.ADMIN.getText()));
                user.setPrivilegesList(currentUserPrivileges);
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

    private Map<BigDecimal, TaskModel> getAllTask() {
        return taskServiceHandlerSubject.notifyObservers();
    }

    private Map<String, OrganizationModel> getAllOrgs() {
        return organizationServiceHandlerSubject.checkOrganization();
    }

    private UserModel createUser(String username, String password, String org_key) {
        BigDecimal newId = new BigDecimal(mapOfAllUsers.size() + 1);
        List<BalanceModel> newBalanceModel = List.of(new BalanceModel(newId, BalanceType.CASH, new BigDecimal(0)),
                new BalanceModel(newId, BalanceType.BITCOIN, new BigDecimal(0)));
        UserStringProperties userStringProperties = new UserStringProperties(new UserStringCriteria(username, "", "", "", "", password));
        //TODO: User does not need an address (privacy)!
        UserObjectProperties userObjectProperties = new UserObjectProperties(newId, new BigDecimal(0),
                new WalletModel(newId, newBalanceModel),
                new AddressModel(newId, "", "", "", "", ""));
        List<String> newOrganizationList = new ArrayList<>();
        List<PrivilegeModel> newPrivilegeList = new ArrayList<>();
        newPrivilegeList.add(new PrivilegeModel(org_key, RoleTypes.ADMIN.getText()));
        newOrganizationList.add(currentOrganization);

        UserListProperties userListProperties = new UserListProperties(new UserListCriteria(newPrivilegeList, new ArrayList<>(), newOrganizationList));

        UserModel newUserModel = new UserModel(userStringProperties, userObjectProperties, userListProperties);

        if (userServiceHandlerSubject.createUser(newUserModel)) {
            controller.create_user_error.setText("Successfully Created User");
        } else {
            controller.create_user_error.setText("Could not create user");
        }
        updateAllMaps(); // necessary since res folder changes dynamically
        return newUserModel;
    }

    private void createOrganizationAndStore(String org_key) {
        BigDecimal newId = new BigDecimal(mapOfAllOrgs.size() + 1);
        AddressModel address = new AddressModel(newId, "", "", "", "", "");

        OrganizationModel newOrganizationModel = new OrganizationModel(newId, org_key, "", address, new ArrayList<>());
        this.currentOrganization = org_key;

        if (organizationServiceHandlerSubject.createOrganization(newOrganizationModel)) {
            controller.create_user_error.setText("Successfully Organization");
        } else {
            controller.create_user_error.setText("Could not create Organization");
        }
        updateAllMaps();
    }

    private String verifyInputs(String title, String points, String description, String skills) {

        if (title == null || title.length() <= 0) {
            return "Title can not be null or empty";
        }

        int strLen = title.length();
        for (int i = 0; i < strLen; i++) {
            if (Character.isWhitespace(title.charAt(i))) {
                return "Title can contain whitespaces";
            }
        }

        try {
            Integer.parseInt(points);
        } catch (Exception e) {
            return "Points needs to be a number"; // TODO: Needs to be a whole number, I guess?? (from agboojer)
        }

        if (description == null || description.length() <= 0) {
            return "Description can not be null or empty";
        }

        if (description.length() > 100) {
            return "Description must be below 100 Charachters";

        }

        if (skills == null) {
            return "Skilles shouldn't be empty";
        }

        return "ok";
    }

    private void moveToInProgress(Pane task) {
        controller.toDoBox.getChildren().remove(task);
        controller.inProgressBox.getChildren().add(task);

        Button button = (Button) task.lookup("#" + task.getId() + "_button");
        button.setOnMouseClicked(
                new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent e) {
                        moveToDone(task);
                    }
                }
        );
        button.setText("CLOSE");
    }

    private void moveToDone(Pane task) {
        controller.inProgressBox.getChildren().remove(task);
        controller.doneBox.getChildren().add(task);

        Button button = (Button) task.lookup("#" + task.getId() + "_button");

        button.setOnMouseClicked(
                new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent e) {
                        moveToInProgress(task);
                    }
                }
        );

        button.setText("REOPEN");
    }

}