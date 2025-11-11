package org.example.veille.controller;

import org.example.veille.entities.Article;
import org.example.veille.service.VeilleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veille")
@CrossOrigin(origins = "*") // Permet toutes les origines
// OU spécifique : @CrossOrigin(origins = "http://localhost:3000")
public class VeilleController {

    private final VeilleService veilleService;

    public VeilleController(VeilleService veilleService) {
        this.veilleService = veilleService;
    }

    @GetMapping("/search")
    public List<Article> search(@RequestParam String query) {
        return veilleService.searchAndSave(query);
    }
    @GetMapping("/articles")
    public List<Article> getArticles() {
        return veilleService.getAllArticles();
    }
}