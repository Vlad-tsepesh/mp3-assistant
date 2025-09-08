package org.example.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.utils.Sanitizer;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.util.HashMap;
import java.util.Map;

public class MusicScraper {
    static private Integer count = 0;
    public String getURL(String song) {
        String url = "";
        try {
            Document doc = Jsoup.connect("https://my.mail.ru/music/search?query=" + song)
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            // Select the script element inside the first track
            Element script = doc.selectFirst("body > div.l-music > div.l-music__block > div > div.l-music__content.l-music__content--not-authorized > div.content-target > div > div > div.b-music__section__search__tracks > div > div.b-music__songs__body > div:nth-child(1) > div > script");

            if (script != null) {
                String json = script.html();

                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> map = mapper.readValue(json, Map.class);// script content is JSON
                url = (String) map.get("url");
            } else {
                System.out.println("Script element not found");
            }
        } catch (HttpStatusException e) {
            System.err.println(++count  +  ". "  + Sanitizer.sanitizeFileName(song) + " " + e.getStatusCode());

        } catch (Exception e) {
            e.printStackTrace();
        }
        return url;
    }
}
