//package chat;
//
////chatbot that responds with sarcasm to everything
//public class SarcBot extends Chatbot {
//
//      //constructor
//	    public SarcBot() 
//	    {
//	        super("SarcasticBot");  //calls Chatbot constructor
//	    }
//	    
//	 
//	     // 1.check if greeting --> give sarcastic greeting
//	     // 2.check if question --> give witty response
//	     // 3.otherwise --> give default response
//	    @Override
//	    public String generateResponse(String input) 
//	       {
//	        //if greeting
//	        if (hasKeyword(input, greetings)) 
//	        {
//	            String[] greetingResponses = 
//	            	{
//	                "Oh wow, 'hello'. How incredibly original.",
//	                "Well well, look who decided to chat. Fantastic.",
//	                "Another greeting. Joy. What's next, small talk?",
//	                "Oh great, a conversation starter. My favorite. ",
//	                "Hello to you too. This is going to be riveting, I can tell.",
//	                "Greetings. Did it take you long to come up with that?"
//	                };
//	      
//	            return getRndmResponse(greetingResponses);
//	        }
//	        
//	        //if question
//	        if (hasKeyword(input, queWords)) 
//	        {
//	            String[] questionResponses = 
//	            	{
//	                "Questions, questions... Did you try thinking for yourself first?",
//	                "Oh wonderful, now I'm a search engine. How delightful.",
//	                "Let me consult my magic 8-ball. Oh wait, I don't have one.",
//	                "That's a fascinating question. Said no one ever.",
//	                "Did you try asking literally anyone else? Just wondering.",
//	                "Questions are great. Really. I live for this stuff."
//	               };
//	        
//	            return getRndmResponse(questionResponses);
//	        }
//	        //if otherwise
//	        String[] defaultResponses = 
//	        	{
//	            "Fascinating. Please, do go on. I'm totally riveted. Really.",
//	            "And here I thought my day couldn't get more exciting.",
//	            "Oh that's... something. Sure. Why not.",
//	            "Well isn't that just spectacular. Truly.",
//	            "I'm on the edge of my seat here. Can't you tell?",
//	            "That's nice. Really nice. Super nice.",
//	            "Wow. Just... wow. I'm overwhelmed with emotion here.",
//	            "How incredibly interesting. I mean that. Totally."
//	            };
//	        return getRndmResponse(defaultResponses);
//	    }
//	}
//
