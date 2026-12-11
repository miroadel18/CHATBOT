//package chat;
//
//import java.util.Scanner; 
//
////main class
//public class ChatEn {
//
//	    
//	    //bots 
//	    private Chatbot frBot;
//	    private Chatbot sarcBot;
//	    private Chatbot profBot;
//	    
//	    //current active bot
//	    private Chatbot currentBot;
//	    
//	    //user info 
//	    private String username;
//	    
//	    //loop is on
//	    private boolean chatActive;
//	    
//	    //scanner for user input
//	    private Scanner scanner;
//	    
//	   //contructor
//	    public ChatEn() 
//	    {
//	        //all three bot objects
//	        this.frBot = new FrBot();
//	        this.sarcBot = new SarcBot();
//	        this.profBot = new ProfBot();
//	        
//	        //no bot selected initially
//	        this.currentBot = null;
//	        
//	        //chat hasn't started yet
//	        this.chatActive = false;
//	        
//	        //create scanner
//	        this.scanner = new Scanner(System.in);
//	        
//	    }
//	    
//	  
//	     //setting up chat
//	     //get username & bot type
//	    public void setup() 
//	    {
//	        System.out.println("================================");
//	        System.out.println("   WELCOME TO CHATBOT  ");
//	        System.out.println("================================");
//	        System.out.println();
//	        
//	        //username
//	        System.out.print("Please enter your name: ");
//	        this.username = scanner.nextLine();
//	        
//	        System.out.println("\nNice to meet you, " + username + "!");
//	        System.out.println();
//	        
//	         //user choose initial bot
//	        chooseBotP();
//	    }
//	    
//	    
//	  
//	     //display menu and user chooses bot personality
//	    private void chooseBotP() 
//	    {
//	        System.out.println("Choose your chatbot personality:");
//	        System.out.println("1. FriendlyBot - Enthusiastic & Supportive");
//	        System.out.println("2. SarcasticBot - Witty & Sarcastic");
//	        System.out.println("3. ProfessionalBot - Formal & Helpful");
//	        System.out.print("\nEnter your choice (1-3): ");
//	        
//	        int choice = 0;
//
//	        if (scanner.hasNextInt())  //check is it a number?
//	        {
//	            choice = scanner.nextInt();  //yes? then read it
//	            scanner.nextLine();
//	        } 
//	        else 
//	        {
//	            scanner.nextLine();  //no? clear it and use default
//	            System.out.println("Invalid input! Defaulting to FriendlyBot.");
//	            choice = 1;
//	        }
//	        
//	        // current bot points to one of the bots 
//	        switch (choice) 
//	        {
//	            case 1:
//	                currentBot = frBot; //points to friendlyBot
//	                break;
//	            case 2:
//	                currentBot = sarcBot; //points to sarcasticBot
//	                break;
//	            case 3:
//	                currentBot = profBot; //points to professionalBot
//	                break;
//	            default:
//	                System.out.println("Invalid choice! Defaulting to FriendlyBot....");
//	                currentBot = frBot;
//	        }
//	        
//	        System.out.println("\n You selected: " + currentBot.getBotName());
//	        System.out.println("\nType 'switch' anytime to change bot personality");
//	        System.out.println("Type 'exit' to quit");
//	        System.out.println("\n================================\n");
//	    }
//	    
//	    //conversation loop
//	    public void startChat() 
//	    {
//	        chatActive = true;
//	        
//	        while (chatActive) 
//	        {
//	            //user input
//	            System.out.print(username + ": ");
//	            String userInput = scanner.nextLine();
//	            
//	            //convert to lowercase
//	            String lowerInput = userInput.toLowerCase();
//	            
//	            if (lowerInput.equals("exit")) 
//	            {
//	                chatActive = false;
//	                break;
//	            }
//	            
//	            if (lowerInput.equals("switch")) 
//	            {
//	            	System.out.println();
//	                chooseBotP();
//	                continue;
//	            }
//	            
//	            //bot response
//	            String botResponse = currentBot.generateResponse(userInput);
//	            
//	            //display response
//	            System.out.println(currentBot.getBotName() + ": " + botResponse);
//	            System.out.println();
//	            
//	        }
//	        
//	        //chat ended
//	        endChat();
//	    }
//	    
//	    //end chat
//	    private void endChat() 
//	    {
//	        System.out.println("\nThanks for chatting, " + username + "!");
//	        System.out.println("Goodbye !");
//	    }
//	    
//	    
//	   //Main
//	    public static void main(String[] args) 
//	    {
//	        Scanner scanner = new Scanner(System.in);
//	        boolean playAgain = true;
//	        
//	        //main loop
//	        while (playAgain) 
//	        {
//	            
//	            ChatEn engine = new ChatEn();
//	            
//	            //setup and start chat
//	            engine.setup();
//	            engine.startChat();
//	            
//	            //asking if user wants to chat again
//	            System.out.print("Do you want to chat with me some more? (yes/no): ");
//	            String response = scanner.nextLine().toLowerCase();
//	            playAgain = response.equals("yes");
//	            System.out.println();
//	        }
//	        
//	        //ending
//	        System.out.println("Thank you for chatting with me !");
//	   
//	        
//	        scanner.close();
//	    }
//	}
//
