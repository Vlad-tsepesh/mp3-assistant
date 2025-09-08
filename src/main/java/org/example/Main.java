package org.example;

import org.example.client.FileDownloader;
import org.example.client.MusicScraper;
import org.example.playlist.CsvWithCommons;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        CsvWithCommons csvWithSongs = new CsvWithCommons();
        MusicScraper scraper = new MusicScraper();
        FileDownloader downloader = new FileDownloader();
        List<String> songs = csvWithSongs.extractSongs();
        for (String song : songs) {
            String url = scraper.getURL(song);
            if (url.isEmpty()) continue;
            downloader.downloadSong(song, scraper.getURL(song));
        }
    }
}
