package chat;

//base class for all chatbot personalities
public abstract class Chatbot implements Responder {

	
	    private String botName;  //bot name e.g."FriendlyBot"

	    //default constructor
	    public Chatbot() 
	    {
	        this.botName="Bot"; //set
	    }

	   //parameter constructor 
	    public Chatbot(String botName) 
	    {
	        this.botName = botName;
	    }
	    
	    //each bot type will implement it differently
	    public abstract String generateResponse(String input);

	    
	   //get bot's name (encapsulation)
	    public String getBotName() 
	    {
	        return botName;
	    }
	   
	     //from (BotName - Personality) to (FriendlyBot - Enthusiastic & Supportive)
	    @Override
	    public String toString() 
	    {
	        return botName;
	    }
	}

