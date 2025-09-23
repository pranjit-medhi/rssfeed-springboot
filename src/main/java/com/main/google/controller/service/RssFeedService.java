package com.main.google.controller.service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.main.google.controller.model.RssFeedDetails;
import org.springframework.stereotype.Service;

import java.net.URL;

@Service
public class RssFeedService {


    public RssFeedDetails getFeedTitles() {
        String feedUrl = "https://news.google.com/rss";
        RssFeedDetails rssFeedDetails = null;

        XmlMapper xmlMapper = new XmlMapper();
        try {
            URL url = new URL(feedUrl);
            rssFeedDetails = xmlMapper.readValue(url, RssFeedDetails.class);

            System.out.println("Feed Title: " + rssFeedDetails.getChannel().getTitle());
            rssFeedDetails.getChannel().getItems().forEach(item ->
                    System.out.println(item.getTitle() + " -> " + item.getDescription()));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return rssFeedDetails;
    }

}
