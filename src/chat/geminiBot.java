package chat;

import java.net.URI; //Uniform Resource Identifier for API 
import java.net.http.HttpClient; //sends HTTP requests
import java.net.http.HttpRequest; //represents the request
import java.net.http.HttpResponse; //holds the response
import java.time.Duration;

//HTTP Client: feature for web requests
//JSON: Manual parsing without external libraries
//API Integration: API communication
//Exception Handling: Try-catch for network errors
//String Manipulation: Building and parsing text


public class geminiBot extends Chatbot {

	    // Gemini API configuration
	    // The API key is NOT written in the code: it is read from the GEMINI_API_KEY
	    // environment variable (see README.md), so it is never shared on GitHub.
	    private static final String API_KEY = System.getenv("GEMINI_API_KEY");
	    private static final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";
	    
	    
	    private HttpClient httpClient; //http request
	    private String personality; 
	    private String systemPrompt; //instructions for AI how to behave according to personality 
	    
	    
	   //constructor (set)
	    public geminiBot(String personality) 
	    {
	        this.personality = personality;
	        this.httpClient = HttpClient.newBuilder() //configuration
	                .connectTimeout(Duration.ofSeconds(10))
	                .build(); //create final httpclient object 
	        
	        //tell AI how to behave based on personality choosen by user
	        switch (personality) 
	        {
	            case "Friendly":
	                this.systemPrompt = "You are a friendly, enthusiastic, and warm chatbot. " +
	                    "Use exclamation points, be encouraging, and show genuine interest in the user. " +
	                    "Keep responses conversational and under 3 sentences.";
	                break;
	                
	            case "Sarcastic":
	                this.systemPrompt = "You are a sarcastic, witty chatbot with playful humor. " +
	                    "Use clever comebacks and dry wit, but stay friendly. " +
	                    "Keep responses short and punchy, under 3 sentences.";
	                break;
	                
	            case "Professional":
	                this.systemPrompt = "You are a formal, polite, and professional chatbot. " +
	                    "Use proper grammar, avoid slang, and maintain a respectful tone. " +
	                    "Keep responses concise and under 3 sentences.";
	                break;
	                
	            default:
	                this.systemPrompt = "You are a helpful chatbot. Keep responses under 3 sentences.";
	        }
	    }
	    
	    
	   //implementing method from Chatbot
	    @Override
	    public String generateResponse(String userMessage) 
	    {
	        if (API_KEY == null || API_KEY.isBlank()) 
	        {
	            return "I can't think without my Gemini API key! Set the GEMINI_API_KEY environment variable (see README.md).";
	        }
	        
	        System.out.println("Sending request to Gemini API...");//for debugging
	        
	        //exception handling
	        try {
	            String fullPrompt = systemPrompt + "\n\nUser: " + userMessage + "\n\nRespond in character:";
	            
	            //contacting Gemini API 
	            String aiResponse = callGeminiAPI(fullPrompt);
	            
	            System.out.println("AI Response received successfully!");//debug
	            return aiResponse;
	           }
	            //for errors
	           catch (Exception e) 
	        {
	            System.err.println("Gemini API Error: " + e.getMessage());
	            e.printStackTrace();
	            return "Sorry, I encountered an error. Please try again!";
	        }
	    }
	    
	    //make http request
	    private String callGeminiAPI(String prompt) throws Exception 
	    {
	        
	        String jsonBody = buildGeminiRequestJSON(prompt);
	        
	        //http request
	        HttpRequest request = HttpRequest.newBuilder()
	                .uri(URI.create(API_URL))
	                .header("Content-Type", "application/json")
	                .header("x-goog-api-key", API_KEY) //the key goes in a header, not in the URL
	                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
	                .timeout(Duration.ofSeconds(30))
	                .build();
	        
	        //debug
	        System.out.println("Sending request...");
	        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
	        
	        System.out.println("API Response Status: " + response.statusCode());
	       
	        if (response.statusCode() != 200) 
	        {
	            System.err.println("API Error Response: " + response.body());
	            throw new Exception("API returned status code: " + response.statusCode());
	        }
	        
	        // Parse response
	        return parseGeminiResponse(response.body());
	    }
	    
	    //Builds JSON request manually
	    private String buildGeminiRequestJSON(String prompt) 
	    {
	        String escapedPrompt = escapeJson(prompt);
	        
	        StringBuilder json = new StringBuilder();
	        json.append("{\n");
	        json.append("  \"contents\": [{\n");
	        json.append("    \"parts\": [{\n");
	        json.append("      \"text\": \"").append(escapedPrompt).append("\"\n");
	        json.append("    }]\n");
	        json.append("  }],\n");
	        json.append("  \"generationConfig\": {\n");
	        json.append("    \"temperature\": 0.7,\n");
	        json.append("    \"topK\": 40,\n");
	        json.append("    \"topP\": 0.95,\n");
	        json.append("    \"maxOutputTokens\": 1024\n");
	        json.append("  }\n");
	        json.append("}");
	        
	        return json.toString();
	    }
	    
	   
	    private String parseGeminiResponse(String jsonResponse) 
	    {
	        try {
	            int textStart = jsonResponse.indexOf("\"text\"");
	            if (textStart == -1) {
	                throw new Exception("No text found in response");
	            }
	            
	            int contentStart = jsonResponse.indexOf("\"", textStart + 7);
	            if (contentStart == -1) {
	                throw new Exception("Invalid response format");
	            }
	            contentStart++;
	            
	            int contentEnd = findClosingQuote(jsonResponse, contentStart);
	            if (contentEnd == -1) {
	                throw new Exception("Invalid response format - no closing quote");
	            }
	            
	            String content = jsonResponse.substring(contentStart, contentEnd);
	            content = unescapeJson(content);
	            
	            return content;
	            
	        } catch (Exception e) {
	            System.err.println("Error parsing response: " + e.getMessage());
	            return "I received a response but had trouble processing it. Please try again!";
	        }
	    }
	    
	   
	    private int findClosingQuote(String str, int startPos) 
	    {
	        boolean escaped = false;
	        for (int i = startPos; i < str.length(); i++) 
	        {
	            char c = str.charAt(i);
	            if (escaped) {
	                escaped = false;
	            } else if (c == '\\') 
	            {
	                escaped = true;
	            } else if (c == '"') 
	            {
	                return i;
	            }
	        }
	        return -1;
	    }
	    
	  
	    private String escapeJson(String str) 
	    {
	        if (str == null) return "";
	        return str.replace("\\", "\\\\")
	                  .replace("\"", "\\\"")
	                  .replace("\n", "\\n")
	                  .replace("\r", "\\r")
	                  .replace("\t", "\\t");
	    }
	    
	   
	    private String unescapeJson(String str) 
	    {
	        if (str == null) return "";
	        return str.replace("\\n", "\n")
	                  .replace("\\r", "\r")
	                  .replace("\\t", "\t")
	                  .replace("\\\"", "\"")
	                  .replace("\\\\", "\\");
	    }
	}