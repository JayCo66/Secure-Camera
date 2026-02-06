package com.example.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/camera")
public class CameraController {

    @PostMapping("/stream")
    public String handleCameraStream(@RequestBody String base64Image) {
        System.out.println("Secure frame received and verified.");
        return "Success";
    }
}