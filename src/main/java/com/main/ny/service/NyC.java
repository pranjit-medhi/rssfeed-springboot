package com.main.ny.service;

import com.main.ny.model.NYTimesResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/ny")
public class NyC {

    private final NYTimesService nyTimesService;


    public NyC(NYTimesService nyTimesService) {
        this.nyTimesService = nyTimesService;
    }

    @GetMapping("/stories/{section}")
    public Mono<ResponseEntity<NYTimesResponse>> getStoriesBySection(@PathVariable String section) {
        return nyTimesService.getStoriesWithParams(section)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
