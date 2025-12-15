package com.blog.alc.service;
import com.blog.alc.model.Article;
import com.blog.alc.repository.ArticleRepository;
import  org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
        articleRepository.save(new Article("Test","Esteban","Texte"));
    }

    //1. Lister tous les articles

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    // 2. Obtenir un article par son ID
    public Article getArticleById(Long id) {
        id = id;
        return articleRepository.findById(id).orElseThrow(()->new RuntimeException("Article non trouvé"));
    }

    // 3. Créer un nouvel article
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

    // 4. Modifier un article
    public Article updateArticle(Long id, Article newArticle) {
        return articleRepository.findById(id).map(article -> {
            article.setTitre(newArticle.getTitre());
            article.setAuteur(newArticle.getAuteur());
            article.setContenu(newArticle.getContenu());
            return articleRepository.save(article);
        }).orElse(null);
    }

    // 5. Supprimer un article
    public List<Article> deleteArticle(Long id) {
        articleRepository.deleteById(id);


        return List.of();
    }


    public List<Article> searchByAuteur(String auteur) {
        return articleRepository.findByAuteurContainingIgnoreCase(auteur);
    }
    public Optional<Article> obtenirParId(Long id) {
        return articleRepository.findById(id);
    }

    public Article modifier(Article article) {
        return articleRepository.save(article);
    }
}