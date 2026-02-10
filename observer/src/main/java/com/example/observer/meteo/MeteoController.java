package com.example.observer.meteo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour démontrer le pattern Observer avec la station météo.
 */
@RestController
@RequestMapping("/api/meteo")
public class MeteoController {

    private final StationMeteo stationMeteo;
    private final AffichageConditions affichageConditions;
    private final AffichageStatistiques affichageStatistiques;
    private final AffichagePrevisions affichagePrevisions;

    public MeteoController() {
        this.stationMeteo = new StationMeteo();
        this.affichageConditions = new AffichageConditions("Écran Principal");
        this.affichageStatistiques = new AffichageStatistiques("Statistiques Journalières");
        this.affichagePrevisions = new AffichagePrevisions("Prévisions 24h");

        // Enregistrer les observateurs par défaut
        stationMeteo.enregistrerObservateur(affichageConditions);
        stationMeteo.enregistrerObservateur(affichageStatistiques);
        stationMeteo.enregistrerObservateur(affichagePrevisions);
    }

    /**
     * Met à jour les mesures météorologiques.
     */
    @PostMapping("/mesures")
    public ResponseEntity<Map<String, Object>> setMesures(@RequestBody Map<String, Float> mesures) {
        Float temperature = mesures.get("temperature");
        Float humidite = mesures.get("humidite");
        Float pression = mesures.get("pression");

        if (temperature == null || humidite == null || pression == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Paramètres requis: temperature, humidite, pression"
            ));
        }

        stationMeteo.setMesures(temperature, humidite, pression);

        return ResponseEntity.ok(Map.of(
                "message", "Mesures mises à jour",
                "observateursNotifies", stationMeteo.getNombreObservateurs(),
                "mesures", Map.of(
                        "temperature", temperature,
                        "humidite", humidite,
                        "pression", pression
                )
        ));
    }

    /**
     * Récupère les mesures actuelles.
     */
    @GetMapping("/mesures")
    public ResponseEntity<Map<String, Float>> getMesures() {
        return ResponseEntity.ok(Map.of(
                "temperature", stationMeteo.getTemperature(),
                "humidite", stationMeteo.getHumidite(),
                "pression", stationMeteo.getPression()
        ));
    }

    /**
     * Récupère tous les affichages.
     */
    @GetMapping("/affichages")
    public ResponseEntity<Map<String, String>> getAffichages() {
        Map<String, String> affichages = new HashMap<>();
        affichages.put("conditions", affichageConditions.getDernierAffichage());
        affichages.put("statistiques", affichageStatistiques.getDernierAffichage());
        affichages.put("previsions", affichagePrevisions.getDernierAffichage());
        return ResponseEntity.ok(affichages);
    }

    /**
     * Récupère l'affichage des conditions.
     */
    @GetMapping("/affichages/conditions")
    public ResponseEntity<Map<String, Object>> getConditions() {
        return ResponseEntity.ok(Map.of(
                "nom", affichageConditions.getNom(),
                "temperature", affichageConditions.getTemperature(),
                "humidite", affichageConditions.getHumidite(),
                "affichage", affichageConditions.getDernierAffichage()
        ));
    }

    /**
     * Récupère les statistiques.
     */
    @GetMapping("/affichages/statistiques")
    public ResponseEntity<Map<String, Object>> getStatistiques() {
        return ResponseEntity.ok(Map.of(
                "nom", affichageStatistiques.getNom(),
                "moyenne", affichageStatistiques.getMoyenne(),
                "min", affichageStatistiques.getTemperatureMin(),
                "max", affichageStatistiques.getTemperatureMax(),
                "nombreMesures", affichageStatistiques.getNombreMesures(),
                "affichage", affichageStatistiques.getDernierAffichage()
        ));
    }

    /**
     * Récupère les prévisions.
     */
    @GetMapping("/affichages/previsions")
    public ResponseEntity<Map<String, Object>> getPrevisions() {
        return ResponseEntity.ok(Map.of(
                "nom", affichagePrevisions.getNom(),
                "pression", affichagePrevisions.getPressionActuelle(),
                "prevision", affichagePrevisions.getPrevision(),
                "affichage", affichagePrevisions.getDernierAffichage()
        ));
    }

    /**
     * Liste les observateurs enregistrés.
     */
    @GetMapping("/observateurs")
    public ResponseEntity<Map<String, Object>> getObservateurs() {
        return ResponseEntity.ok(Map.of(
                "nombre", stationMeteo.getNombreObservateurs(),
                "observateurs", stationMeteo.getObservateurs()
        ));
    }

    /**
     * Réinitialise les statistiques.
     */
    @PostMapping("/statistiques/reset")
    public ResponseEntity<Map<String, String>> resetStatistiques() {
        affichageStatistiques.reinitialiser();
        return ResponseEntity.ok(Map.of("message", "Statistiques réinitialisées"));
    }
}
