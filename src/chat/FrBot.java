//package chat;
//
////chatbot that responds ennthusiasticly to everything
//public class FrBot extends Chatbot{
//
//	//constructor
//	    public FrBot() 
//	    {
//	        super("FriendlyBot");  //calls Chatbot constructor
//	    }
//	    
//	     //1.check if greeting --> give enthusiastic greeting
//	     //2.check if question --> give helpful response
//	     //3.otherwise --> give default response
//	    @Override
//	    public String generateResponse(String input) 
//	    {
//	        //if greeting
//	        if (hasKeyword(input, greetings)) 
//	        {
//	            //bot will randomly pick 
//	            String[] greetingResponses = 
//	            	{
//	                "OMG HI!!! How are you doing today?!",
//	                "HEYYY!!! I'm SO happy to chat with you!",
//	                "HELLO HELLO!!! What's up?!",
//	                "OH WOW HI!!!  You just made my day!",
//	                "HEY THERE!!!  So excited to talk!",
//	                "HIIII!!! How's your day going?!" , "I was waiting to hear from youuu, HOW'S YOU!!"
//	               };
//	            // Return random greeting
//	            return getRndmResponse(greetingResponses);
//	        }
//	       
//	        //if question
//	        if (hasKeyword(input, queWords)) 
//	        {
//	            String[] questionResponses = 
//	            	{
//	                "Great question!!! 😊 Let me help you with that! 💕",
//	                "Ooh I LOVE questions!!! ✨ Let's figure this out together!",
//	                "That's so thoughtful to ask! 🌟 I'll do my best to help!",
//	                "AMAZING question!!! 🎉 I'm here to help!",
//	                "What a wonderful thing to ask! 💕 Let me think...",
//	                "You're so curious! 😊 I love it! Let's explore this!"
//	                };
//	            
//	            // Return random question response
//	            return getRndmResponse(questionResponses);
//	        }
//	        
//	        //if otherwise
//	        String[] defaultResponses = 
//	        	{
//	            "That's SO interesting!!! 🌟 Tell me more!",
//	            "I LOVE chatting with you!!! 💕 This is great!",
//	            "Wow!!! 😊 I'm so excited to hear that! ✨",
//	            "That's amazing!!! 🎉 You're awesome!",
//	            "Oh I totally get you!!! 💕 Keep going!",
//	            "This is such a fun conversation!!! 😄 What else?",
//	            "You're so cool!!! 🌟 I'm enjoying this!",
//	            "I'm learning so much from you!!! ✨ Tell me more!"
//	           };
//	        
//	        // Return random default response
//	        return getRndmResponse(defaultResponses);
//	    }
//	}
//	
//
