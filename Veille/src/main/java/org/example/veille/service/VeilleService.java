package org.example.veille.service;

import org.example.veille.entities.Article;
import org.example.veille.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class VeilleService {

    private final ArticleRepository articleRepository;
    private final WebClient webClient;

    @Value("${tavily.api-key}")
    private String apiKey;

    public VeilleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
        this.webClient = WebClient.create("https://api.tavily.com");
    }

    public List<Article> searchAndSave(String query) {
        var response = webClient.post()
                .uri("/search")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .bodyValue("{\"query\": \"" + query + "\"}")
                .retrieve()
                .bodyToMono(TavilyResponse.class)
                .block();

        if (response == null || response.results == null) return List.of();

        List<Article> articles = response.results.stream()
                .map(r -> new Article(null, r.title, r.content, r.url, query))
                .toList();

        return articleRepository.saveAll(articles);
    }

    // Classe interne pour mapper la réponse JSON
    public static class TavilyResponse {
        public List<Result> results;
        public static class Result {
            public String title;
            public String content;
            public String url;
        }
    }
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }
}