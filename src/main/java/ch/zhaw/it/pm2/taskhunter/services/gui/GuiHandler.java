package ch.zhaw.it.pm2.taskhunter.services.gui;

import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;

public class GuiHandler {

    public static GuiController controller;

    public static void setController(GuiController contr) {
        controller = contr;
    }

    public void makeTask() {
        String title = controller.new_task_title.getText();
        String pointsString = controller.new_task_points.getText();
        String description = controller.new_task_description.getText();

        String verify = verifyInputs(title, pointsString, description);

        if (verify.equals("ok")) {

            makeLeaderBoard("TEST", "DEVEL", "45");


            if (description.length() > 29) {
                description = description.substring(0, 29) + "- \n" + description.substring(29);
            }

            int points = Integer.parseInt(pointsString);

            Pane newTask = new Pane();
            newTask.setPrefSize(134.0, 95.0);
            newTask.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
            newTask.getStyleClass().add("task");
            newTask.setId(title);

            Text titleText = new Text();
            newTask.getChildren().add(titleText);
            titleText.getStyleClass().add("large-text-tasks");
            titleText.setText(title);

            Text pointsText = new Text();
            newTask.getChildren().add(pointsText);
            pointsText.getStyleClass().add("large-text-tasks");
            pointsText.setText("POINTS: " + points);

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
            accept.setId(title + "_button");
            accept.setText("ACCEPT");
            accept.setPrefSize(57, 18);
            accept.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
            accept.getStyleClass().add("button-task");
            accept.getStyleClass().add("small-text-tasks");
            accept.setOnMouseClicked(
                    new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent e) {
                            moveToInProgress(newTask);
                        }
                    }
            );

            titleText.setLayoutX(6);
            titleText.setLayoutY(13);

            pointsText.setLayoutX(50);
            pointsText.setLayoutY(13);

            descriptionTitle.setLayoutX(6);
            descriptionTitle.setLayoutY(32);

            descriptionBody.setLayoutX(6);
            descriptionBody.setLayoutY(43);

            accept.setLayoutX(39);
            accept.setLayoutY(60);

            controller.toDoBox.getChildren().add(newTask);
            controller.toDoBox.setPrefHeight(controller.toDoBox.getChildren().size() * 95.0);

            newTask.setLayoutY(newTask.getLayoutY() + 10);
            
            controller.create_task_error.setText("Succesfully Created Task");

        } else {
            controller.create_task_error.setText(verify);
        }

    }

    public String login(){
        //TODO: Make login
        return "ok";
    }

    public void makeLeaderBoard(String name, String role, String points){

        HBox user = new HBox();
        user.setPrefSize(500.0, 35.0);
        user.getStylesheets().add(getClass().getResource("../../css/stylesheet.css").toExternalForm());
        user.getStyleClass().add("task-list");

        Pane emptyPane = new Pane();
        emptyPane.setPrefSize(5, 20.0);
        user.getChildren().add(emptyPane);

        Pane namePane = new Pane();
        namePane.setPrefSize(145, 20.0);
        Text nameText = new Text();
        nameText.setText("NAME");
        namePane.getChildren().add(nameText);
        user.getChildren().add(namePane);
        nameText.getStyleClass().add("large-text-tasks");

        Pane rolePane = new Pane();
        rolePane.setPrefSize(200, 20.0);
        Text roleText = new Text();
        roleText.setText("ROLE");
        rolePane.getChildren().add(roleText);
        user.getChildren().add(rolePane);
        roleText.getStyleClass().add("large-text-tasks");

        Pane pointPane = new Pane();
        pointPane.setPrefSize(150, 20.0);
        Text pointsText = new Text();
        pointsText.setText("POINTS");
        pointPane.getChildren().add(pointsText);
        user.getChildren().add(pointPane);
        pointsText.getStyleClass().add("large-text-tasks");

        controller.leaderboard.getChildren().add(user);

    }

    private String verifyInputs(String title, String points, String description) {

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
            return "Points needs to be a number";
        }

        if (description == null || description.length() <= 0) {
            return "Description can not be null or empty";
        }

        if (description.length() > 60) {
            return "Description must be below 60 Charachters";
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