package com.blog.alc.repository;

import com.blog.alc.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByAuteurContainingIgnoreCase(String auteur);
    @Query("SELECT a FROM Article a WHERE LOWER(a.auteur) LIKE LOWER(CONCAT('%', :auteur, '%'))")
    List<Article> rechercherParAuteur(@Param("auteur") String auteur);

}

