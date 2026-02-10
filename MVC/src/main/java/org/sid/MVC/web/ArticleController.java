package org.sid.MVC.web;

import org.sid.MVC.entities.Article;
import org.sid.MVC.services.*;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService service;
    private final ImageStorageService imageService;

    public ArticleController(
            ArticleService service,
            ImageStorageService imageService) {
        this.service = service;
        this.imageService = imageService;
    }

    // ➕ Ajouter un article AVEC images
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Article addArticle(
            @RequestPart("article") Article article,
            @RequestPart("images") List<MultipartFile> images
    ) throws IOException {

        List<String> imageLinks = new ArrayList<>();

        for (MultipartFile img : images) {
            imageLinks.add(imageService.saveImage(img));
        }

        article.setImages(imageLinks);
        return service.save(article);
    }

    // 📄 Tous les articles (pagination)
    @GetMapping
    public Page<Article> getAll(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getAll(page, size);
    }

    @GetMapping("/{id}")
    public Article getArticleById(@PathVariable Long id) {
        return service.getArticleById(id);
    }


    // ✏️ MODIFIER
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Article update(
            @PathVariable Long id,
            @RequestPart("article") Article updated,
            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) throws IOException {

        Article a = service.getArticleById(id);

        a.setNom(updated.getNom());
        a.setPrix(updated.getPrix());
        a.setCategorie(updated.getCategorie());
        a.setTailles(updated.getTailles());
        a.setColors(updated.getColors());
        a.setStatus(updated.getStatus());



        if (images != null) {
            List<String> links = new ArrayList<>();
            for (MultipartFile img : images) {
                links.add(imageService.saveImage(img));
            }
            a.setImages(links);
        }

        return service.save(a);
    }



    // 📂 Articles par catégorie
    @GetMapping("/categorie/{cat}")
    public Page<Article> byCategorie(
            @PathVariable String cat,
            @RequestParam int page,
            @RequestParam int size) {

        return service.getByCategorie(cat, page, size);
    }

    // ❌ Supprimer un article
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
