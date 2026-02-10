package com.example.observer;

import com.example.observer.newsletter.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le pattern Observer avec la newsletter.
 */
class NewsletterObserverTest {

    private Newsletter newsletter;
    private AbonneEmail abonne1;
    private AbonneEmail abonne2;

    @BeforeEach
    void setUp() {
        newsletter = new Newsletter("Test Newsletter");
        abonne1 = new AbonneEmail("Alice", "alice@test.com");
        abonne2 = new AbonneEmail("Bob", "bob@test.com");
    }

    @Test
    @DisplayName("Inscrire un abonné augmente le nombre d'abonnés")
    void inscrire_AugmenteNombre() {
        assertEquals(0, newsletter.getNombreAbonnes());

        newsletter.inscrire(abonne1);

        assertEquals(1, newsletter.getNombreAbonnes());
    }

    @Test
    @DisplayName("Inscrire deux fois le même email échoue")
    void inscrireDeuxFois_Echoue() {
        boolean premier = newsletter.inscrire(abonne1);
        boolean second = newsletter.inscrire(new AbonneEmail("Alice2", "alice@test.com"));

        assertTrue(premier);
        assertFalse(second);
        assertEquals(1, newsletter.getNombreAbonnes());
    }

    @Test
    @DisplayName("Désinscrire un abonné diminue le nombre d'abonnés")
    void desinscrire_DiminueNombre() {
        newsletter.inscrire(abonne1);
        newsletter.inscrire(abonne2);

        boolean desinscrit = newsletter.desinscrire("alice@test.com");

        assertTrue(desinscrit);
        assertEquals(1, newsletter.getNombreAbonnes());
    }

    @Test
    @DisplayName("Désinscrire un email inexistant échoue")
    void desinscrireInexistant_Echoue() {
        boolean desinscrit = newsletter.desinscrire("inconnu@test.com");

        assertFalse(desinscrit);
    }

    @Test
    @DisplayName("Publier un article notifie tous les abonnés")
    void publierArticle_NotifieTousLesAbonnes() {
        newsletter.inscrire(abonne1);
        newsletter.inscrire(abonne2);

        newsletter.publierArticle("Test", "Contenu", "Auteur", "tech");

        assertEquals(1, abonne1.getNombreNotifications());
        assertEquals(1, abonne2.getNombreNotifications());
    }

    @Test
    @DisplayName("Publier un article l'ajoute à la liste des articles")
    void publierArticle_AjouteALaListe() {
        Article article = newsletter.publierArticle("Titre", "Contenu", "Auteur", "tech");

        assertEquals(1, newsletter.getNombreArticles());
        assertEquals("Titre", newsletter.getArticlesPublies().get(0).getTitre());
    }

    @Test
    @DisplayName("Un abonné avec catégorie reçoit uniquement les articles correspondants")
    void abonneAvecCategorie_RecoitUniquementCorrespondants() {
        AbonneEmail abonneTech = new AbonneEmail("Tech Fan", "tech@test.com", Set.of("tech"));
        AbonneEmail abonneSport = new AbonneEmail("Sport Fan", "sport@test.com", Set.of("sport"));

        newsletter.inscrire(abonneTech);
        newsletter.inscrire(abonneSport);

        newsletter.publierArticle("Article Tech", "Contenu", "Auteur", "tech");

        assertEquals(1, abonneTech.getNombreNotifications());
        assertEquals(0, abonneSport.getNombreNotifications());
    }

    @Test
    @DisplayName("Un abonné sans catégorie reçoit tous les articles")
    void abonneSansCategorie_RecoitTout() {
        newsletter.inscrire(abonne1); // Pas de catégorie spécifiée

        newsletter.publierArticle("Tech", "Contenu", "Auteur", "tech");
        newsletter.publierArticle("Sport", "Contenu", "Auteur", "sport");

        assertEquals(2, abonne1.getNombreNotifications());
    }

    @Test
    @DisplayName("Ajouter une catégorie à un abonné fonctionne")
    void ajouterCategorie_Fonctionne() {
        abonne1.ajouterCategorie("tech");
        abonne1.ajouterCategorie("science");

        Set<String> categories = abonne1.getCategoriesAbonnees();

        assertEquals(2, categories.size());
        assertTrue(categories.contains("tech"));
        assertTrue(categories.contains("science"));
    }

    @Test
    @DisplayName("Supprimer une catégorie d'un abonné fonctionne")
    void supprimerCategorie_Fonctionne() {
        abonne1.ajouterCategorie("tech");
        abonne1.ajouterCategorie("science");

        abonne1.supprimerCategorie("tech");

        assertEquals(1, abonne1.getCategoriesAbonnees().size());
        assertFalse(abonne1.getCategoriesAbonnees().contains("tech"));
    }

    @Test
    @DisplayName("Effacer les notifications fonctionne")
    void effacerNotifications_Fonctionne() {
        newsletter.inscrire(abonne1);
        newsletter.publierArticle("Test", "Contenu", "Auteur", "tech");
        assertEquals(1, abonne1.getNombreNotifications());

        abonne1.effacerNotifications();

        assertEquals(0, abonne1.getNombreNotifications());
    }

    @Test
    @DisplayName("Article contient les bonnes informations")
    void article_ContientBonnesInfos() {
        Article article = new Article("Titre", "Contenu", "Auteur", "tech");

        assertEquals("Titre", article.getTitre());
        assertEquals("Contenu", article.getContenu());
        assertEquals("Auteur", article.getAuteur());
        assertEquals("tech", article.getCategorie());
        assertNotNull(article.getDatePublication());
        assertNotNull(article.getDatePublicationFormatee());
    }

    @Test
    @DisplayName("Notification contient les bonnes informations")
    void notification_ContientBonnesInfos() {
        newsletter.inscrire(abonne1);
        newsletter.publierArticle("Test Article", "Contenu", "Auteur", "tech");

        Notification notification = abonne1.getNotifications().get(0);

        assertEquals("Alice", notification.getDestinataire());
        assertEquals("alice@test.com", notification.getEmailDestinataire());
        assertEquals("Test Article", notification.getArticle().getTitre());
        assertNotNull(notification.getDateEnvoi());
    }

    @Test
    @DisplayName("estInscrit retourne le bon résultat")
    void estInscrit_RetourneBonResultat() {
        newsletter.inscrire(abonne1);

        assertTrue(newsletter.estInscrit("alice@test.com"));
        assertFalse(newsletter.estInscrit("inconnu@test.com"));
    }

    @Test
    @DisplayName("getAbonne retourne l'abonné correct")
    void getAbonne_RetourneCorrect() {
        newsletter.inscrire(abonne1);

        Abonne trouve = newsletter.getAbonne("alice@test.com");

        assertNotNull(trouve);
        assertEquals("Alice", trouve.getNom());
    }
}
