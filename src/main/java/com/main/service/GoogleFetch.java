package com.main.service;

import com.main.model.TrendingItem;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GoogleFetch {

    private final WebClient webClient = WebClient.create("https://trends.google.com");


    public GoogleFetch() {
    }

    public List<TrendingItem> fetchItems(){
        String html = String.valueOf(webClient.get().uri("https://trends.google.com/trending?geo=IN&hl=en-US&category=18")
                .retrieve()
                .bodyToMono(String.class));
        Document doc = Jsoup.parse(html, "", Parser.xmlParser());
        Elements items = doc.select("item");
        System.out.println(html);
        List<TrendingItem> trends = new ArrayList<>();

        for (Element item : items) {
            String title = item.selectFirst("title").text();
            String link = item.selectFirst("link").text();
            String traffic = item.selectFirst("ht\\:approx_traffic") != null
                    ? item.selectFirst("ht\\:approx_traffic").text()
                    : "N/A";
            String description = item.selectFirst("description").text();
            String pubDate = item.selectFirst("pubDate").text();

            TrendingItem trend = new TrendingItem();
            trend.setTitle(title);
            trend.setUrl(link);
            trend.setRelevanceScore(parseTraffic(traffic)); // custom parser
            trend.setFetchedAt(LocalDateTime.now());
            trends.add(trend);
        }
        return trends;
    }

    private double parseTraffic(String traffic) {
        // Example: "200K+" → 200000, "2M+" → 2000000
        traffic = traffic.replace("+", "").trim().toUpperCase();
        if (traffic.endsWith("K")) {
            return Double.parseDouble(traffic.replace("K", "")) * 1000;
        } else if (traffic.endsWith("M")) {
            return Double.parseDouble(traffic.replace("M", "")) * 1000000;
        }
        try {
            return Double.parseDouble(traffic);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
