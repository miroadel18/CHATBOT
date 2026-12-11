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
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import java.net.URL;

public class chatWindow extends Application {

		
		    // UI Components
		    private VBox messageContainer;
		    private ScrollPane scrollPane;
		    private TextField inputField;
		    private Button sendButton;
		    private Label currentBotLabel;
		    private VBox mainLayout;
		    
		    //Bots
		    private Chatbot friendlyBot;
		    private Chatbot sarcasticBot;
		    private Chatbot professionalBot;
		    private Chatbot currentBot;
		    
		    // User info
		    private String username = "User";
		    private database.UserInfo userInfo;
		    private database db;
		    
		    // Bot
		    private boolean waitingForBotName = true;
		    private boolean waitingForPersonality = false;
		    private String botCustomName = "Bot";
		    private String botPersonality = "Friendly";
		    
		    // User text bubble color
		    private String userBubbleColor = "#FFFFFF";  
		    
		    // Constructor
		    public chatWindow() 
		    {
		    }
		    //constructor
		    public chatWindow(String username, database.UserInfo userInfo, database db) 
		    {
		        this.username = username;
		        this.userInfo = userInfo;
		        this.db = db;
		    }
		    
		    @Override
		    public void start(Stage primaryStage) 
		    {
	
		    	
		    	friendlyBot = new geminiBot("Friendly");
		    	   sarcasticBot = new geminiBot("Sarcastic");
		    	   professionalBot = new geminiBot("Professional");
		    	   
		    	   
		        currentBot = friendlyBot;
		        
		        // Main container
		        mainLayout = new VBox(10);
		        mainLayout.setPadding(new Insets(15));
		        mainLayout.setStyle("-fx-background-color: #1a1a1a;");
		        
		        // TOP: Title + Current Bot
		        VBox topSection = createTopSection();
		        
		        // CENTER: Message display 
		        messageContainer = new VBox(10);
		        messageContainer.setPadding(new Insets(15));
		        messageContainer.setStyle("-fx-background-color: transparent;");
		        
		        scrollPane = new ScrollPane(messageContainer);
		        scrollPane.setFitToWidth(true);
		        scrollPane.setPrefHeight(450);
		        scrollPane.setStyle(
		            "-fx-background: transparent; " +
		            "-fx-background-color: transparent; " +
		            "-fx-border-color: transparent;"
		        );
		        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
		        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
		        
		        // BOTTOM: Input section
		        HBox inputSection = createInputSection();
		        
		        // Add spacer to push input box down
		        VBox.setVgrow(scrollPane, Priority.ALWAYS);
		        mainLayout.getChildren().addAll(topSection, scrollPane, inputSection);
		        
		        // phone size
		        Scene scene = new Scene(mainLayout, 400, 700);
		        
		        
		        primaryStage.setTitle("Chatbot");
		        primaryStage.setScene(scene);
		        primaryStage.setResizable(false);
		        primaryStage.show();
		        
		        //welcome message
		        if (userInfo != null && userInfo.isReturning) 
		        {
		            displayMessage("SYSTEM", "Welcome back, " + username + "!");
		            displayMessage("SYSTEM", "Last visit: " + userInfo.getFormattedLastVisit());
		        } else 
		        {
		            displayMessage("SYSTEM", "Welcome, " + username + "!");
		        }
		        
		        displayMessage("SYSTEM", "What would you like to name me?");
		    }
		    
		    public void launchChat(Stage stage) 
		    {
		        start(stage);
		    }
		    
		    private VBox createTopSection() 
		    {
		        VBox topBox = new VBox(5);
		        topBox.setAlignment(Pos.CENTER);
		        
		        Label titleLabel = new Label("CHATBOT");
		        titleLabel.setFont(Font.font("Times New Roman", FontWeight.BOLD, 24));
		        titleLabel.setStyle("-fx-text-fill: #89CFF0;");  // BABY BLUE
		        
		        currentBotLabel = new Label("You're chatting with: " + botCustomName + "!");
		        currentBotLabel.setFont(Font.font("SF Pro Text", FontWeight.NORMAL, 14));
		        currentBotLabel.setStyle("-fx-text-fill: #b0b0b0;");
		        
		        topBox.getChildren().addAll(titleLabel, currentBotLabel);
		        return topBox;
		    }
		    
		    private HBox createInputSection() 
		    {
		        HBox inputBox = new HBox(8);
		        inputBox.setAlignment(Pos.CENTER);
		        inputBox.setPadding(new Insets(10, 15, 20, 15));
		        inputBox.setStyle("-fx-background-color: transparent;");
		        
		        //nput container
		        HBox inputBubble = new HBox(10);
		        inputBubble.setAlignment(Pos.CENTER_LEFT);
		        inputBubble.setPadding(new Insets(8, 12, 8, 12));
		        inputBubble.setPrefHeight(50);
		        inputBubble.setMaxWidth(Double.MAX_VALUE);
		        HBox.setHgrow(inputBubble, Priority.ALWAYS);
		        inputBubble.setStyle(
		            "-fx-background-color: #2a2a2a; " +
		            "-fx-background-radius: 25; " +
		            "-fx-border-radius: 25; " +
		            "-fx-border-color: #3a3a3a; " +
		            "-fx-border-width: 1;"
		        );
		        
		        // Input field
		        inputField = new TextField();
		        inputField.setPromptText("Type your message...");
		        inputField.setPrefHeight(35);
		        inputField.setFont(Font.font("SF Pro Text", 14));
		        inputField.setStyle(
		            "-fx-background-color: transparent; " +
		            "-fx-text-fill: white; " +
		            "-fx-prompt-text-fill: #888888; " +
		            "-fx-border-color: transparent; " +
		            "-fx-background-insets: 0; " +
		            "-fx-padding: 0;"
		        );
		        inputField.setMaxWidth(Double.MAX_VALUE);
		        HBox.setHgrow(inputField, Priority.ALWAYS);
		        
		        // Send button 
		        sendButton = new Button("Send");
		        sendButton.setPrefWidth(60);
		        sendButton.setPrefHeight(35);
		        sendButton.setFont(Font.font("SF Pro Text", FontWeight.BOLD, 13));
		        sendButton.setStyle(
		            "-fx-background-color: #FFFFFF; " +  // white
		            "-fx-text-fill: black; " +            // Black text
		            "-fx-background-radius: 18; " +
		            "-fx-cursor: hand; " +
		            "-fx-border-color: transparent;"
		        );
		        
		        // Hover effect
		        sendButton.setOnMouseEntered(e -> 
		            sendButton.setStyle(
		                "-fx-background-color: #D3D3D3; " +  
		                "-fx-text-fill: black; " +
		                "-fx-background-radius: 18; " +
		                "-fx-cursor: hand;"
		            )
		        );
		        sendButton.setOnMouseExited(e -> 
		            sendButton.setStyle(
		                "-fx-background-color: #FFFFFF; " +  // Back to pastel blue
		                "-fx-text-fill: black; " +
		                "-fx-background-radius: 18; " +
		                "-fx-cursor: hand;"
		            )
		        );
		        
		        sendButton.setOnAction(e -> handleSend());
		        inputField.setOnAction(e -> handleSend());
		        
		        inputBubble.getChildren().addAll(inputField, sendButton);
		        inputBox.getChildren().add(inputBubble);
		        
		        return inputBox;
		    }
		    
		    private void handleSend() 
		    {
		        String userInput = inputField.getText().trim();
		        
		        if (userInput.isEmpty()) 
		        {
		            return;
		        }
		        
		        displayMessage("You", userInput);
		        
		        if (userInfo != null) 
		        {
		            db.saveMessage(userInfo.userId, botCustomName, botPersonality, "user", userInput);
		        }
		        
		        inputField.clear();
		        
		        if (waitingForBotName) 
		        {
		            handleBotNaming(userInput);
		            return;
		        }
		        
		        if (waitingForPersonality) 
		        {
		            handlePersonalitySelection(userInput);
		            return;
		        }
		        
		        
		        // CHECK FOR PERSONALITY SWITCH DURING CONVERSATION
		        String lowerInput = userInput.toLowerCase();
		        if (lowerInput.contains("switch") || lowerInput.contains("change")) 
		        {
		            if (lowerInput.contains("friendly")) 
		            {
		                switchBot(friendlyBot, "Friendly");
		                displayMessage("SYSTEM", "Switched to Friendly mode!");
		                return;
		            } else if (lowerInput.contains("sarcastic")) 
		            {
		                switchBot(sarcasticBot, "Sarcastic");
		                displayMessage("SYSTEM", "Switched to Sarcastic mode!");
		                return;
		            } else if (lowerInput.contains("professional")) 
		            {
		                switchBot(professionalBot, "Professional");
		                displayMessage("SYSTEM", "Switched to Professional mode!");
		                return;
		            } else {
		                // User typed just "switch" without personality
		                displayMessage("SYSTEM", "Which personality would you like?\n\n" +
		                    "- Friendly\n" +
		                    "- Sarcastic\n" +
		                    "- Professional\n\n" +
		                    "Type: switch [personality name]");
		                return;
		            }
		        }
		        
		        // CHECK FOR EXIT COMMAND
		        if (lowerInput.equals("exit") || lowerInput.equals("bye")) 
		        {
		            displayMessage("SYSTEM", "Goodbye! Thanks for chatting!");
		            if (db != null) {
		                db.closeConnection();
		            }
		            System.exit(0);  // Close 
		        }
		        
		        String botResponse = currentBot.generateResponse(userInput);
		        displayMessage(botCustomName, botResponse);
		        
		        if (userInfo != null) 
		        {
		            db.saveMessage(userInfo.userId, botCustomName, botPersonality, "bot", botResponse);
		        }
		    }
		    private void handleBotNaming(String name) 
		    {
		        if (name.length() < 2 || name.length() > 10) 
		        {
		            displayMessage("SYSTEM", "Please choose a name between 2 and 10 characters.");
		            return;
		        }
		        
		        botCustomName = name;
		        waitingForBotName = false;
		        waitingForPersonality = true;
		        
		        currentBotLabel.setText("You're chatting with: " + botCustomName + "!");
		        
		        displayMessage("SYSTEM", "Nice to meet you! I'm " + botCustomName + " now!");
		        displayMessage("SYSTEM", "I can chat in 3 different styles:\n\n" +
		            "- Friendly (enthusiastic & warm)\n" +
		            "- Sarcastic (witty & playful)\n" +
		            "- Professional (formal & polite)\n\n" +
		            "Which style would you like?");
		    }
		    
		    private void handlePersonalitySelection(String input) 
		    {
		        String choice = input.toLowerCase().trim();
		        
		        if (choice.contains("friendly") || choice.equals("1")) 
		        {
		            switchBot(friendlyBot, "Friendly");
		            waitingForPersonality = false;
		            displayMessage("SYSTEM", "Great! I'll chat in a Friendly style!");
		            
		        } else if (choice.contains("sarcastic") || choice.equals("2")) 
		        {
		            switchBot(sarcasticBot, "Sarcastic");
		            waitingForPersonality = false;
		            displayMessage("SYSTEM", "Oh, sarcastic? How original. Let's do this!");
		            
		        } else if (choice.contains("professional") || choice.equals("3")) 
		        {
		            switchBot(professionalBot, "Professional");
		            waitingForPersonality = false;
		            displayMessage("SYSTEM", "Understood. I will maintain a Professional demeanor.");
		            
		        } else 
		        {
		            displayMessage("SYSTEM", "I didn't understand that. Please type: Friendly, Sarcastic, or Professional");
		        }
		    }
		    
		    private void switchBot(Chatbot newBot, String personality) 
		    {
		        currentBot = newBot;
		        botPersonality = personality;
		        currentBotLabel.setText("You're chatting with: " + botCustomName + " (" + botPersonality + ")!");
		        
		        //background for each bot
		        switch (personality) 
		        {
		            case "Friendly":
		                setBackgroundImage("/backgrounds/friendly.png");
		                break;
		            case "Sarcastic":
		                setBackgroundImage("/backgrounds/sarcastic.png");
		                break;
		            case "Professional":
		                setBackgroundImage("/backgrounds/professional.png");
		                break;
		        }
		    }
		    
		    private void setBackgroundImage(String imagePath) 
		    {
		        URL imageURL = getClass().getResource(imagePath);

		        if (imageURL == null) 
		        {
		            System.err.println("Background image not found: " + imagePath);
		            
		            switch (imagePath) 
		            {
		                case "/backgrounds/friendly.png":
		                    mainLayout.setStyle("-fx-background-color: #e8f5e9;");
		                    break;
		                case "/backgrounds/sarcastic.png":
		                    mainLayout.setStyle("-fx-background-color: #fff3e0;");
		                    break;
		                case "/backgrounds/professional.png":
		                    mainLayout.setStyle("-fx-background-color: #e3f2fd;");
		                    break;
		            }
		            return;
		        }

		        Image bg = new Image(imageURL.toExternalForm());
		        
		        // FILL ENTIRE WINDOW
		        BackgroundSize bgSize = new BackgroundSize(
		            100,        // 100% width
		            100,        // 100% height
		            true,       
		            true,       
		            false,      
		            true       
		        );
		        
		        BackgroundImage bgImage = new BackgroundImage(
		            bg,
		            BackgroundRepeat.NO_REPEAT,
		            BackgroundRepeat.NO_REPEAT,
		            BackgroundPosition.CENTER,  
		            bgSize
		        );
		        mainLayout.setBackground(new Background(bgImage));
		    }
		    
		    private void displayMessage(String sender, String message) 
		    {
		        HBox bubbleContainer = new HBox();
		        bubbleContainer.setPadding(new Insets(5, 10, 5, 10));
		        
		        Label bubbleLabel = new Label(message);
		        bubbleLabel.setWrapText(true);
		        bubbleLabel.setMaxWidth(280);
		        bubbleLabel.setFont(Font.font("SF Pro Text", 14));
		        bubbleLabel.setPadding(new Insets(12, 16, 12, 16));
		        
		        boolean isUser = sender.equals("You");
		        
		        if (isUser) 
		        {
		            
		            bubbleLabel.setStyle(
		                "-fx-background-color: " + userBubbleColor + "; " +
		                "-fx-text-fill: black; " +  
		                "-fx-background-radius: 18; " +
		                "-fx-border-radius: 18;"
		            );
		            bubbleContainer.setAlignment(Pos.CENTER_RIGHT);
		            bubbleContainer.getChildren().add(bubbleLabel);
		            
		        } else 
		        {
		            // BOT MESSAGE 
		            bubbleLabel.setStyle(
		                "-fx-background-color: #2a2a2a; " +
		                "-fx-text-fill: white; " +
		                "-fx-background-radius: 18; " +
		                "-fx-border-radius: 18;"
		            );
		            bubbleContainer.setAlignment(Pos.CENTER_LEFT);
		            
		            VBox botBubbleBox = new VBox(3);
		            Label senderLabel = new Label(sender);
		            senderLabel.setFont(Font.font("SF Pro Text", FontWeight.NORMAL, 11));
		            senderLabel.setStyle("-fx-text-fill: #888888;");
		            senderLabel.setPadding(new Insets(0, 0, 0, 16));
		            
		            botBubbleBox.getChildren().addAll(senderLabel, bubbleLabel);
		            bubbleContainer.getChildren().add(botBubbleBox);
		        }
		        
		        messageContainer.getChildren().add(bubbleContainer);
		        
		        javafx.application.Platform.runLater(() -> 
		        {
		            messageContainer.layout();
		            scrollPane.setVvalue(1.0);
		        });
		    }
		    
		    public static void main(String[] args) {
		        launch(args);
		    }
	}