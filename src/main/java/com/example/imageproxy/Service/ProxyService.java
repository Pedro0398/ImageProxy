package com.example.imageproxy.Service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URL;

@Service
public class ProxyService {
    public ProxyService(){}

    public byte[] downloadAndResizeImage(String imageUrl) {
        try {
            URL url = URI.create(imageUrl).toURL();
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            // Download and Formats the image
            Thumbnails.of(url)
                    .size(600, 600)
                    .outputFormat("jpg")
                    .toOutputStream(outputStream); // Applies all formats and saves the image

            return outputStream.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Image Error: " + e.getMessage());
        }
    }
}
