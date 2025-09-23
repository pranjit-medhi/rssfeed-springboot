package com.main.google.controller;

import com.main.google.controller.model.TrendingItem;
import com.main.google.controller.service.GoogleFetch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/google")
public class GoogleC {

    @Autowired
    private GoogleFetch googleFetch;

    @GetMapping
    public ResponseEntity<List<TrendingItem>> getGoogle(){
        final List<TrendingItem> trendingItems = googleFetch.fetchItems();
        return new ResponseEntity<>(trendingItems,HttpStatus.OK);
    }
}
