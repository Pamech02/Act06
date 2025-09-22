package com.miapp.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/")
    public String home() {
        return "<h1>Jose Carlos Perez Pamech</h1><p>Carnet: 17005131</p>";
    }
}
