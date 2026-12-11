package chat;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class loginPage extends Application {

	    private TextField nameField;
	    private String username;
	    private database db;

	    @Override
	    public void start(Stage primaryStage) 
	    {

	        //initialize database connection
	        db = new database();

	        // Main container
	        VBox container = new VBox(25);
	        container.setAlignment(Pos.CENTER);
	        container.setPadding(new Insets(60, 40, 60, 40));
	        container.setStyle("-fx-background-color: #1a1a1a;"); //dark color

	        // Title
	        Label titleLine1 = new Label("Ready?");
	        titleLine1.setFont(Font.font("Times New Roman", FontWeight.THIN, 48));
	        titleLine1.setStyle("-fx-text-fill: #FAD4D8; ");// pink

	        Label titleLine2 = new Label("Let's Chat.");
	        titleLine2.setFont(Font.font("SF Pro Display", FontWeight.BOLD, 48));
	        titleLine2.setStyle("-fx-text-fill: #FAD4D8;");//pink

	        Label subtitle = new Label("Enter your name to begin");
	        subtitle.setFont(Font.font("SF Pro Text", FontWeight.NORMAL, 16));
	        subtitle.setStyle("-fx-text-fill: #b0b0b0;"); //gray i think

	        VBox titleBox = new VBox(5);
	        titleBox.setAlignment(Pos.CENTER);
	        titleBox.getChildren().addAll(titleLine1, titleLine2);

	        
	        // Input section
	        VBox inputSection = new VBox(15);
	        inputSection.setAlignment(Pos.CENTER);
	        inputSection.setPadding(new Insets(40, 30, 40, 30));
	        inputSection.setMaxWidth(380);
	        inputSection.setStyle(
	            "-fx-background-color: transparent; " +
	            "-fx-background-radius: 25; " +
	            "-fx-border-radius: 25; " +
	            "-fx-border-color: #F5F5DC; " +
	            "-fx-border-width: 2;"
	        );
            //
	        nameField = new TextField();
	        nameField.setPromptText("Enter your name");
	        nameField.setPrefHeight(55);
	        nameField.setMaxWidth(320);
	        nameField.setFont(Font.font("SF Pro Text", 16));
	        nameField.setStyle(
	            "-fx-background-color: #2a2a2a; " +
	            "-fx-text-fill: white; " +
	            "-fx-prompt-text-fill: #888888; " +
	            "-fx-background-radius: 12; " +
	            "-fx-border-radius: 12; " +
	            "-fx-padding: 15; " +
	            "-fx-border-color: #3a3a3a; " +
	            "-fx-border-width: 1;"
	        );
            
	        //continue button
	        //first appearance 
	        Button continueButton = new Button("Continue");
	        continueButton.setPrefHeight(55);
	        continueButton.setMaxWidth(320);
	        continueButton.setFont(Font.font("SF Pro Text", FontWeight.MEDIUM, 18));
	        continueButton.setStyle(
	            "-fx-background-color: #FFC0CB; " +
	            "-fx-text-fill: black; " +
	            "-fx-background-radius: 12; " +
	            "-fx-cursor: hand; " +
	            "-fx-font-weight: bold;"
	        );

	        //hovering appearance 
	        continueButton.setOnMouseEntered(e ->
	            continueButton.setStyle(
	                "-fx-background-color: #FAD4D8; " +
	                "-fx-text-fill: black; " +
	                "-fx-background-radius: 12; " +
	                "-fx-cursor: hand; " +
	                "-fx-font-weight: bold;"
	            )
	        );
	        //after hovering appearance 
	        continueButton.setOnMouseExited(e ->
	            continueButton.setStyle(
	                "-fx-background-color: #FFC0CB; " +
	                "-fx-text-fill: black; " +
	                "-fx-background-radius: 12; " +
	                "-fx-cursor: hand; " +
	                "-fx-font-weight: bold;"
	            )
	        );

	        
	        // Event handling
	        continueButton.setOnAction(e -> handleLogin(primaryStage));
	        nameField.setOnAction(e -> handleLogin(primaryStage));

	        inputSection.getChildren().addAll(nameField, continueButton);
	        container.getChildren().addAll(titleBox, subtitle, inputSection);

	        Scene scene = new Scene(container, 400, 700);
	        primaryStage.setTitle("Chatbot");
	        primaryStage.setScene(scene);
	        primaryStage.setResizable(false);
	        primaryStage.show();
	    }

	    private void handleLogin(Stage stage) 
	    {
	        username = nameField.getText().trim();

	        if (username.isEmpty()) 
	        {
	            System.out.println("Username field is empty!");
	            nameField.setStyle(
	                "-fx-background-color: #2a2a2a; " +
	                "-fx-text-fill: white; " +
	                "-fx-prompt-text-fill: #FAD4D8; " +
	                "-fx-background-radius: 12; " +
	                "-fx-border-radius: 12; " +
	                "-fx-padding: 15; " +
	                "-fx-border-color: #FAD4D8; " +
	                "-fx-border-width: 2;"
	            );
	            nameField.setPromptText("Please enter your name");
	            return;
	        }

	        database.UserInfo userInfo = db.checkOrCreateUser(username);
	        System.out.println("UserInfo returned: " + userInfo);

	        if (userInfo != null) 
	        {
	            System.out.println("User logged in: " + username);
	            stage.close();
	            Stage chatStage = new Stage();
	            chatWindow chat = new chatWindow(username, userInfo, db);
	            chat.launchChat(chatStage);
	        } else {
	            System.out.println("Login failed: userInfo is null");
	            Alert alert = new Alert(Alert.AlertType.ERROR);
	            alert.setTitle("Login Error");
	            alert.setHeaderText("Unable to log in");
	            alert.setContentText("Database connection failed or user could not be created.");
	            alert.showAndWait();
	        }
	    }

	    public static void main(String[] args) 
	    {
	        launch(args);
	    }
	}
