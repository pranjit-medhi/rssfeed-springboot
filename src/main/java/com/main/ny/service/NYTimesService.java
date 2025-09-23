package com.main.ny.service;

import com.main.ny.model.NYTimesResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

@Service
public class NYTimesService {

    private final WebClient webClient;

    private final GeminiService geminiService;

    private static final Logger logger = LoggerFactory.getLogger(NYTimesService.class);

    @Value("${nytimes.api.key}")
    private String apiKey;

    public NYTimesService(WebClient webClient, GeminiService geminiService) {
        this.webClient = webClient;
        this.geminiService = geminiService;
    }

    public Mono<NYTimesResponse> getStoriesWithParams(String section) {
        logger.info("inside the getStoriesWithParams method");
        Mono<NYTimesResponse> nyTimesResponseMono = null;
        try {
            UriComponentsBuilder builder = UriComponentsBuilder.fromPath("/{section}.json")
                    .queryParam("api-key", apiKey);
            String url = builder.buildAndExpand(section).toUriString();
            nyTimesResponseMono = webClient.get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(NYTimesResponse.class);

            nyTimesResponseMono.subscribe(response -> {
                if (response.getResults() != null) {
                    response.getResults().forEach(article -> {
//                    System.out.println("📰 " + article.getTitle());
//                    System.out.println("   📖 " + article.getAbstractText());
//                    System.out.println();
                        geminiService.askGemini(article.getAbstractText());
                    });
                }
            });
        }
        catch (Exception e){
            logger.error("Error in getStoriesWithParams method: "+e);
        }
            return nyTimesResponseMono;
        }
    }
