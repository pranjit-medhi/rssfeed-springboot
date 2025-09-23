package com.main.ny.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;

    private static final Logger logger = LoggerFactory.getLogger(GeminiService.class);

    public GeminiService(Client client) {
        this.client = client;
    }


    public void askGemini(String abstractText) {
        logger.info("inside the askGemini method");
        String prompt = """
                "You are a LinkedIn growth expert. I will give you content (e.g., trending topic, news, or insight). 
                Your job is to turn it into a viral LinkedIn post that grabs attention, sparks conversation, and encourages engagement.
                         
                Important: Write only the LinkedIn post itself. Do not include any introductory text like "Here’s your post" or explanations
                   
                Guidelines:
                            
                Hook the reader with a bold statement or surprising fact in the first 2 lines.
                            
                Keep sentences short and scannable (no long paragraphs).
                            
                Add storytelling or context so it feels human, not just data.
                            
                Use a conversational but professional tone.
                            
                End with a thought-provoking question or call to action to drive comments.
                            
                Make it under 200 words.
                            
                Format with line breaks for readability.
                            
                Here’s the content:
                """ + abstractText;
        try {
            final GenerateContentResponse generateContentResponse = client.models.generateContent("gemini-2.5-flash",
                    prompt, null);
            System.out.println("content" + generateContentResponse.text());
        } catch (Exception e) {
            logger.error("Error in askgemini method " + e);
        }
    }
}
