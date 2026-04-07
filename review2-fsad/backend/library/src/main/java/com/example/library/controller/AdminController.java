package com.example.library.controller;

import com.example.library.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ResourceRepository resRepo;

    @GetMapping("/dashboard")
    public Map<String, Object> stats() {

        Map<String, Object> map = new HashMap<>();

        map.put("totalResources", resRepo.count());
        map.put("activeUsers", userRepo.count());
        map.put("averageRating", 4.5);

        return map;
    }
}