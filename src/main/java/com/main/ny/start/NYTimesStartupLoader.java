package com.main.ny.start;

import com.main.ny.service.NYTimesService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NYTimesStartupLoader {

    private final NYTimesService nyTimesService;

    public NYTimesStartupLoader(NYTimesService nyTimesService) {
        this.nyTimesService = nyTimesService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void preloadStories() {
        nyTimesService.getStoriesWithParams("technology")
                .doOnSuccess(response -> System.out.println("Preloaded stories on startup"))
                .doOnError(error -> System.err.println("Failed to preload: " + error.getMessage()))
                .subscribe();
    }
}