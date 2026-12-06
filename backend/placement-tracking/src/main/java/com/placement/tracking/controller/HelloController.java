
package com.placement.tracking.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(originPatterns = {
    "http://localhost:5173",
    "https://*.vercel.app"
})
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Placement Preparation and Tracking System API is working!";
    }
}
