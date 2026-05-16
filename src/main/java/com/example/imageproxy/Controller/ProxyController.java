package com.example.imageproxy.Controller;

import com.example.imageproxy.Service.ProxyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProxyController {

    @Autowired
    ProxyService service;

    @GetMapping(value = "/img", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> testEndpoint(@RequestParam("url") String imageUrl) {


        byte[] imageBytes = service.downloadAndResizeImage(imageUrl);

        return ResponseEntity.ok(imageBytes);
    }
}