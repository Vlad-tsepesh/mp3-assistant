package org.example.client;

import org.example.utils.Sanitizer;

import java.io.*;
import java.net.*;

public class FileDownloader {
    static Integer count = 0;
    public void downloadSong(String name, String url) {

        String songId = url.substring(url.indexOf("file/") + 5, url.indexOf(".mp3"));

        String fileURL = "https:" + url +"?k2=" + songId;

        String safeName = Sanitizer.sanitizeFileName(name);
        String savePath = "./mp3/" + safeName +".mp3";

        try (BufferedInputStream in = new BufferedInputStream(new URL(fileURL).openStream());
             FileOutputStream fileOutputStream = new FileOutputStream(savePath)) {
            
            byte dataBuffer[] = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
                fileOutputStream.write(dataBuffer, 0, bytesRead);
            }
            System.out.println( ++count +". " + safeName +".mp3. Download completed.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
