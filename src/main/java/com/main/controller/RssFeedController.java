package com.main.controller;

import com.main.model.RssFeedDetails;
import com.main.service.RssFeedService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rss")
public class RssFeedController {

    private final RssFeedService rssFeedService;

    public RssFeedController(RssFeedService rssFeedService) {
        this.rssFeedService = rssFeedService;
    }

    @GetMapping
    public ResponseEntity<RssFeedDetails> getRssFeed() {
        return new ResponseEntity<>(rssFeedService.getFeedTitles(), HttpStatus.OK);
    }
}
