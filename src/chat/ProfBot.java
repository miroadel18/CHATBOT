//package chat;
//
//
////chatbot that responds formally to everything
//public class ProfBot extends Chatbot {
//
//	    //constructor
//	    public ProfBot() 
//	    {
//	        super("ProfessionalBot");  //calls Chatbot constructor
//	    }
//	    
//	     
//	     //1.check if greeting --> give formal greeting
//	     //2.check if question --> give helpful, professional response
//	     //3.otherwise --> give default response
//	    @Override
//	    public String generateResponse(String input) 
//	    {
//	        //if greeting
//	        if (hasKeyword(input, greetings)) 
//	        {
//	            
//	            String[] greetingResponses = 
//	            	{
//	                "Good day. I am here to assist you. How may I be of service?",
//	                "Greetings. I hope you are doing well. How can I help you today?",
//	                "Hello. Thank you for reaching out. What can I assist you with?",
//	                "Good to hear from you. How may I provide assistance?",
//	                "Welcome. I am at your service. What do you need?",
//	                "Salutations. How may I be of help to you today?"
//	                };
//	           
//	            return getRndmResponse(greetingResponses);
//	        }
//	        
//	        // if question
//	        if (hasKeyword(input, queWords)) 
//	        {
//	            
//	            String[] questionResponses = 
//	            	{
//	                "That is an excellent inquiry. I shall endeavor to provide assistance.",
//	                "I acknowledge your question. Allow me to help you with that matter.",
//	                "Thank you for your question. I will do my best to address it properly.",
//	                "I appreciate your inquiry. Let me provide you with the information you need.",
//	                "A valid question indeed. I am here to offer my expertise.",
//	                "I understand your question. Please allow me to assist you with this."
//	               };
//	            
//	            return getRndmResponse(questionResponses);
//	        }
//	        
//	        
//	       //otherwise
//	        String[] defaultResponses = 
//	        	{
//	            "I understand. Please feel free to share any additional information.",
//	            "Noted. Is there anything specific I can help you with?",
//	            "I see. How may I assist you further with this matter?",
//	            "Understood. Do you require any additional assistance?",
//	            "Thank you for sharing that. How else may I be of service?",
//	            "I acknowledge your message. Please let me know if you need anything.",
//	            "Very well. I am here if you need further support.",
//	            "I appreciate your input. Is there anything else I can help with?"
//	            };
//	        
//	        return getRndmResponse(defaultResponses);
//	    }
//	}
//	
//
