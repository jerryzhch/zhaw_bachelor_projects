package ch.zhaw.it.pm2.taskhunter.services.gui;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.mvc.models.*;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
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

//    private final GenericApi organizationsApi = new GenericApi("res/organizations");
//    private final GenericApi usersApi = new GenericApi("res/users");
//    private final GenericApi tasksApi = new GenericApi("res/tasks");
//    private final TaskServiceHandler taskServiceHandler = new TaskServiceHandler(tasksApi);
//    private final UserServiceHandler userServiceHandler = new UserServiceHandler(usersApi);

    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject;
    private final UserServiceHandlerSubject userServiceHandlerSubject;
    private final TaskServiceHandlerSubject taskServiceHandlerSubject;

    public static GuiController controller;

    private static UserModel userModel;

    public static void setController(GuiController contr) {
        controller = contr;
    }

    public static void setUserModel(UserModel user) {
        userModel = user;
    }

    public GuiHandler(OrganizationServiceHandlerSubject organizationServiceHandlerSubject, UserServiceHandlerSubject userServiceHandlerSubject, TaskServiceHandlerSubject taskServiceHandlerSubject) {
        this.organizationServiceHandlerSubject = organizationServiceHandlerSubject;
        this.userServiceHandlerSubject = userServiceHandlerSubject;
        this.taskServiceHandlerSubject = taskServiceHandlerSubject;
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

        this.currentUser = username;
        this.currentOrganization = org_key;

        //TODO: Make login
        if (checkLogin()) {
            controller.initializeModel(userModel);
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


            //populate GUI with user data
            showTask("task_id_1", "TEST_1", 20, "Test if a testing task passes the test", "TaskHunter", "TODO");
            showTask("task_id_2", "TEST_2", 20, "Test if a testing task passes the test", "TaskHunter", "INPROGRESS");
            showUserOnLeaderboard("TEST_USER_1", "DevOps", "180");
            showUserOnLeaderboard("TEST_USER_2", "Designer", "165");
            showUserSkill("TEST_SKILL_1");
            showUserSkill("TEST_SKILL_2");
            // showUserWallet(42); --> causes target invocation exception

            return true;
        } else {
            controller.login_error.setText("Credentials not valid");
            return false;
        }
    }

    private boolean checkLogin() {
        String org_key = controller.org_key.getText();
        String username = controller.username.getText();
        String password = controller.password.getText();
//        if (username.length() < 4) {
//            // username to small
//            controller.username.setText("");
//            controller.login_error.setText("Username too small");
//            return false;
//        }
//        if (password.length() < 8) {
//            // password to small
//            controller.password.setText("");
//            controller.login_error.setText("Password too small");
//            return false;
//        }
//        if (org_key.length() < 4) {
//            controller.org_key.setText("");
//            controller.login_error.setText("Organization name too small");
//            return false;
//        }

        setUserModel(checkUser(username, password));
        OrganizationModel organization = checkOrganization(org_key);

        System.out.println(organization);


//        Map<BigDecimal, JsonElement> orgMap = organizationsApi.get();
//        int mapSize = orgMap.size();
//        if (mapSize == 0) {
//            // no organization there, make user admin
//        } else {
//            if (checkIfOrgExist(orgMap, org_key)) {
//                if (checkIfUserExist(usersApi.get(), username, password, org_key)) {
//                    this.currentUser = username;
//                    this.currentOrganization = org_key;
//                    return true;
//                }
//            } else {
//                // make new user
//            }
//            // make new user
//        }
        return false;
    }

    private UserModel checkUser(String username, String password) {
        Map<BigDecimal, UserModel> users = userServiceHandlerSubject.checkUser();
        if (users.values().size() != 0) {
            for (UserModel user: users.values()) {
                if (user.getUsername().equals(username)) {
                    return user;
                }
            }
        }
        createUser(username, password);
        BigDecimal id = new BigDecimal(userServiceHandlerSubject.checkUser().size());
        //TODO: make method in subject. Do not access notifyObserver method directly!
        return userServiceHandlerSubject.notifyObservers(id);
    }

    private OrganizationModel checkOrganization(String orgKey) {
        Map<String, OrganizationModel> organizations = organizationServiceHandlerSubject.checkOrganization();
        if (organizations.values().size() != 0) {
            for (OrganizationModel organization : organizations.values()) {
                if (organization.getOrganizationKey().equals(orgKey)) {
                    return organization;
                }
            }
        }
        createOrganization(orgKey);
        //TODO: make method in subject. Do not access notifyObserver method directly!
        return organizationServiceHandlerSubject.notifyObservers(orgKey);
    }

    private boolean checkIfUserBelongsToOrg(String org_key, UserModel userObject) {
        /* List<String> orgListOfUser = userObject.getOrganizations();
        for (String id : orgListOfUser) {
            String orgJson = organizationsApi.get(id);
            OrganizationModel organizationModel = new Gson().fromJson(orgJson, OrganizationModel.class);
            if (organizationModel.getOrganizationKey().equals(org_key)) {
                return true;
            }
        }
        controller.login_error.setText("User doesn't belong to organisation " + org_key); */
        return false;
    }

    private boolean checkPassword(UserModel userObject, String password) {
        if (userObject.getPasswordHash().equals(PasswordEncryption.encryptPassword(password))) {
            // login !
            return true;
        }
        controller.login_error.setText("Password wrong");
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
        createUser(name, password);
    }

    private void createUser(String username, String password) {
        BigDecimal newId = new BigDecimal(userServiceHandlerSubject.checkUser().size() + 1);
        List<BalanceModel> newBalanceModel = List.of(new BalanceModel(newId, BalanceType.CASH, new BigDecimal(0)),
                new BalanceModel(newId, BalanceType.BITCOIN, new BigDecimal(0)));
        UserStringProperties userStringProperties = new UserStringProperties(new UserStringCriteria(username, "", "", "", "", password));
        UserObjectProperties userObjectProperties = new UserObjectProperties(newId, new BigDecimal(0),
                new WalletModel(newId, newBalanceModel),
                //TODO: User does not need an address (privacy)!
                new AddressModel(newId, "", "", "", "", ""));
        UserListProperties userListProperties = new UserListProperties(new UserListCriteria(new ArrayList<>(), new ArrayList<>(), new ArrayList<>()));

        UserModel newUserModel = new UserModel(userStringProperties, userObjectProperties, userListProperties);

        if (userServiceHandlerSubject.createUser(newUserModel)) {
            controller.create_user_error.setText("Successfully Created User");
        } else {
            controller.create_user_error.setText("Could not create user");
        }
    }

    private void createOrganization(String orgkey) {
        BigDecimal newId = new BigDecimal(organizationServiceHandlerSubject.checkOrganization().size() + 1);
        AddressModel address = new AddressModel(newId, "", "", "", "", "");

        OrganizationModel newOrganizationModel = new OrganizationModel(newId, orgkey, "", address, new ArrayList<>());

        if (organizationServiceHandlerSubject.createOrganization(newOrganizationModel)) {
            controller.create_user_error.setText("Successfully Organization");
        } else {
            controller.create_user_error.setText("Could not create Organization");
        }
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