package com.example.library.controller;

import com.example.library.model.Resource;
import com.example.library.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.*;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin("*")
public class ResourceController {

    @Autowired
    private ResourceRepository repo;

    // ✅ Absolute path (project folder)
    private final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    // ✅ UPLOAD API (FINAL FIX)
    @PostMapping("/upload")
    public String upload(
            @RequestParam String title,
            @RequestParam String category,
            @RequestParam String description,
            @RequestParam MultipartFile file
    ) {
        try {
            // ✅ Create uploads folder
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // ✅ Unique filename
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            String filePath = UPLOAD_DIR + fileName;

            // ✅ MANUAL FILE SAVE (WORKS 100%)
            File dest = new File(filePath);

            try (InputStream input = file.getInputStream();
                 FileOutputStream output = new FileOutputStream(dest)) {

                byte[] buffer = new byte[1024];
                int bytesRead;

                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }
            }

            System.out.println("File saved at: " + dest.getAbsolutePath());

            // ✅ Save to DB
            Resource r = new Resource();
            r.setTitle(title);
            r.setCategory(category);
            r.setDescription(description);
            r.setFileUrl(fileName);
            r.setDownloads(0);
            r.setRating(0);

            repo.save(r);

            System.out.println("Saved in DB!");

            return "Uploaded";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    // ✅ GET ALL
    @GetMapping
    public List<Resource> getAll() {
        return repo.findAll();
    }

    // ✅ DOWNLOAD
    @GetMapping("/download/{id}")
    public Resource download(@PathVariable Long id) {
        Optional<Resource> r = repo.findById(id);

        if (r.isPresent()) {
            Resource res = r.get();
            res.setDownloads(res.getDownloads() + 1);
            repo.save(res);
            return res;
        }
        return null;
    }
}