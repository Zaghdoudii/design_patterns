package com.example.observer.newsletter;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Controller REST pour démontrer le pattern Observer avec la newsletter.
 */
@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {

    private final Newsletter newsletter;

    public NewsletterController() {
        this.newsletter = new Newsletter("Tech Weekly");
    }

    /**
     * Inscrit un nouvel abonné.
     */
    @PostMapping("/abonnes")
    public ResponseEntity<Map<String, Object>> inscrire(@RequestBody Map<String, Object> request) {
        String nom = (String) request.get("nom");
        String email = (String) request.get("email");

        @SuppressWarnings("unchecked")
        List<String> categories = (List<String>) request.get("categories");

        if (nom == null || email == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Paramètres requis: nom, email"
            ));
        }

        AbonneEmail abonne;
        if (categories != null && !categories.isEmpty()) {
            abonne = new AbonneEmail(nom, email, Set.copyOf(categories));
        } else {
            abonne = new AbonneEmail(nom, email);
        }

        boolean inscrit = newsletter.inscrire(abonne);

        if (inscrit) {
            return ResponseEntity.ok(Map.of(
                    "message", "Inscription réussie",
                    "nom", nom,
                    "email", email,
                    "categories", abonne.getCategoriesAbonnees()
            ));
        } else {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Cet email est déjà inscrit"
            ));
        }
    }

    /**
     * Désinscrit un abonné.
     */
    @DeleteMapping("/abonnes/{email}")
    public ResponseEntity<Map<String, String>> desinscrire(@PathVariable String email) {
        boolean desinscrit = newsletter.desinscrire(email);

        if (desinscrit) {
            return ResponseEntity.ok(Map.of(
                    "message", "Désinscription réussie",
                    "email", email
            ));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Liste tous les abonnés.
     */
    @GetMapping("/abonnes")
    public ResponseEntity<Map<String, Object>> getAbonnes() {
        return ResponseEntity.ok(Map.of(
                "newsletter", newsletter.getNom(),
                "nombreAbonnes", newsletter.getNombreAbonnes(),
                "abonnes", newsletter.getListeAbonnes()
        ));
    }

    /**
     * Récupère les informations d'un abonné.
     */
    @GetMapping("/abonnes/{email}")
    public ResponseEntity<Map<String, Object>> getAbonne(@PathVariable String email) {
        Abonne abonne = newsletter.getAbonne(email);

        if (abonne == null) {
            return ResponseEntity.notFound().build();
        }

        if (abonne instanceof AbonneEmail abonneEmail) {
            return ResponseEntity.ok(Map.of(
                    "nom", abonne.getNom(),
                    "email", abonne.getEmail(),
                    "categories", abonneEmail.getCategoriesAbonnees(),
                    "nombreNotifications", abonneEmail.getNombreNotifications()
            ));
        }

        return ResponseEntity.ok(Map.of(
                "nom", abonne.getNom(),
                "email", abonne.getEmail()
        ));
    }

    /**
     * Publie un nouvel article.
     */
    @PostMapping("/articles")
    public ResponseEntity<Map<String, Object>> publierArticle(@RequestBody Map<String, String> request) {
        String titre = request.get("titre");
        String contenu = request.get("contenu");
        String auteur = request.get("auteur");
        String categorie = request.getOrDefault("categorie", "general");

        if (titre == null || contenu == null || auteur == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Paramètres requis: titre, contenu, auteur"
            ));
        }

        Article article = newsletter.publierArticle(titre, contenu, auteur, categorie);

        return ResponseEntity.ok(Map.of(
                "message", "Article publié",
                "article", Map.of(
                        "titre", article.getTitre(),
                        "auteur", article.getAuteur(),
                        "categorie", article.getCategorie(),
                        "date", article.getDatePublicationFormatee()
                ),
                "abonnesNotifies", newsletter.getNombreAbonnes()
        ));
    }

    /**
     * Liste tous les articles publiés.
     */
    @GetMapping("/articles")
    public ResponseEntity<Map<String, Object>> getArticles() {
        List<Map<String, String>> articles = newsletter.getArticlesPublies().stream()
                .map(a -> Map.of(
                        "titre", a.getTitre(),
                        "auteur", a.getAuteur(),
                        "categorie", a.getCategorie(),
                        "date", a.getDatePublicationFormatee()
                ))
                .toList();

        return ResponseEntity.ok(Map.of(
                "newsletter", newsletter.getNom(),
                "nombreArticles", newsletter.getNombreArticles(),
                "articles", articles
        ));
    }

    /**
     * Récupère les notifications d'un abonné.
     */
    @GetMapping("/abonnes/{email}/notifications")
    public ResponseEntity<Map<String, Object>> getNotifications(@PathVariable String email) {
        Abonne abonne = newsletter.getAbonne(email);

        if (abonne == null) {
            return ResponseEntity.notFound().build();
        }

        if (abonne instanceof AbonneEmail abonneEmail) {
            List<Map<String, String>> notifications = abonneEmail.getNotifications().stream()
                    .map(n -> Map.of(
                            "article", n.getArticle().getTitre(),
                            "categorie", n.getArticle().getCategorie(),
                            "date", n.getDateEnvoiFormatee()
                    ))
                    .toList();

            return ResponseEntity.ok(Map.of(
                    "abonne", email,
                    "nombreNotifications", abonneEmail.getNombreNotifications(),
                    "notifications", notifications
            ));
        }

        return ResponseEntity.ok(Map.of("abonne", email, "notifications", List.of()));
    }

    /**
     * Informations sur la newsletter.
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getInfo() {
        return ResponseEntity.ok(Map.of(
                "nom", newsletter.getNom(),
                "nombreAbonnes", newsletter.getNombreAbonnes(),
                "nombreArticles", newsletter.getNombreArticles()
        ));
    }
}
