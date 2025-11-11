package org.example.veille.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Lob
    @Column(columnDefinition = "TEXT")
    private String content;
    private String url;
    private String query;
    private LocalDateTime searchDate;

    public Article(Long id, String title, String content, String url, String query) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.url = url;
        this.query = query;
        this.searchDate = LocalDateTime.now();
    }
    @PrePersist
    public void onCreate() {
        this.searchDate = LocalDateTime.now();
    }
}
