package org.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // ===== MENU BAR =====
        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(
                new Menu("File"),
                new Menu("Edit"),
                new Menu("Theme"),
                new Menu("Help")
        );

        // ===== TABLE =====
        TableView<Student> table = new TableView<>();

        TableColumn<Student, Number> idCol = new TableColumn<>("ID");
        TableColumn<Student, String> firstCol = new TableColumn<>("First Name");
        TableColumn<Student, String> lastCol = new TableColumn<>("Last Name");
        TableColumn<Student, String> deptCol = new TableColumn<>("Department");
        TableColumn<Student, String> majorCol = new TableColumn<>("Major");
        TableColumn<Student, String> emailCol = new TableColumn<>("Email");

        table.getColumns().addAll(idCol, firstCol, lastCol, deptCol, majorCol, emailCol);
        table.setItems(FXCollections.observableArrayList());

        // ===== RIGHT FORM =====
        VBox form = new VBox(10);

        TextField firstName = new TextField();
        firstName.setPromptText("First Name");

        TextField lastName = new TextField();
        lastName.setPromptText("Last Name");

        TextField department = new TextField();
        department.setPromptText("Department");

        TextField major = new TextField();
        major.setPromptText("Major");

        TextField email = new TextField();
        email.setPromptText("Email");

        TextField image = new TextField();
        image.setPromptText("imageURL");

        Button clearBtn = new Button("Clear");
        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn = new Button("Edit");

        form.getChildren().addAll(
                firstName, lastName, department, major, email, image,
                clearBtn, addBtn, deleteBtn, editBtn
        );

        form.setPrefWidth(250);
        form.setStyle("-fx-background-color: #66ff00; -fx-padding: 20;");

        // ===== LEFT SIDEBAR =====
        VBox leftBar = new VBox();
        leftBar.setPrefWidth(150);
        leftBar.setStyle("-fx-background-color: #b87a2d;");

        Label profile = new Label("Profile");
        leftBar.getChildren().add(profile);

        // ===== MAIN LAYOUT =====
        BorderPane root = new BorderPane();

        root.setTop(menuBar);
        root.setLeft(leftBar);
        root.setCenter(table);
        root.setRight(form);

        Scene scene = new Scene(root, 900, 500);

        stage.setTitle("FSC CSC325 _ Full Stack Project");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}