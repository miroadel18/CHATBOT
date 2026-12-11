package chat;

	 //any class that implements Responder must have this method

public interface Responder {

	   //generates a response to the user 
	    String generateResponse(String input);
	    
}

