package org.sid.MVC.repository;

import org.sid.MVC.entities.Article;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    Page<Article> findByCategorie(
            String categorie,
            Pageable pageable
    );
}
