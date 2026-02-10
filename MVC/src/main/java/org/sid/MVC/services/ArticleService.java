package org.sid.MVC.services;

import org.sid.MVC.entities.Article;
import org.sid.MVC.repository.ArticleRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ArticleService {

    private final ArticleRepository repo;

    public ArticleService(ArticleRepository repo) {
        this.repo = repo;
    }

    public Article save(Article article) {
        return repo.save(article);
    }

    public Page<Article> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Page<Article> getByCategorie(
            String categorie, int page, int size) {

        return repo.findByCategorie(
                categorie,
                PageRequest.of(page, size)
        );
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Article getArticleById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));
    }
}
