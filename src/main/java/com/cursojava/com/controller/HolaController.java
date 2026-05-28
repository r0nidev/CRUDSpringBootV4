package com.cursojava.com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/prueba")
public class HolaController {

    @GetMapping
    public ResponseEntity<Map<String, String>> prueba(){
        return ResponseEntity.ok(Map.of("status", "it works!"));
    }
}
