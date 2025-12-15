package com.blog.alc.controller;

import com.blog.alc.model.Article;
import com.blog.alc.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class ArticleController {

@Autowired
  private ArticleService articleService;

    // GET / → Affiche la liste des articles (index.html)
    @GetMapping("/")
    public String listerArticles(Model model){
        model.addAttribute("articles",articleService.getAllArticles());
        return "index";
    }
    @GetMapping("/nouveau")
    public String afficherformulaireCreation(Model model){
    model.addAttribute("article",new Article());
    return "forme";
   }
   @GetMapping("/detail/{id}")
    public String afficherDetailArticle(@PathVariable Long id, Model model) {
      Article article = articleService.getArticleById(id);
        model.addAttribute("article", article);
        return "detail"; // Va chercher detail.html dans templates/
    }

   @GetMapping("/auteur")
   public String listerArticles(@RequestParam(required = false) String auteur, Model model) {
       if (auteur != null && !auteur.isEmpty()) {
           model.addAttribute("articles", articleService.getClass());
       } else {
           model.addAttribute("articles", articleService.getAllArticles());
       }
       return "index";

   }

    @PostMapping("/nouveau")
    public String creerArticle(@ModelAttribute Article article) {
        articleService.createArticle(article);
        return "redirect:/";
    }

    // GET /{id} → Affiche les détails d’un article (detail.html)

    @GetMapping("/{id}/modifier")
    public String afficherFormulaireModification(@PathVariable Long id, Model model) {
        Article article = articleService.getArticleById(id);
        if (article == null) return "redirect:/";
        model.addAttribute("article", article);
        return "form";
    }
    @PostMapping("/{id}/modifier")
    public String modifierArticle(@PathVariable Long id, @ModelAttribute Article article) {
        articleService.updateArticle(id, article);
        return "redirect:/";
    }
}

