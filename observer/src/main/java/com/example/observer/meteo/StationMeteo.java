package com.example.observer.meteo;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujet concret représentant une station météorologique.
 * Collecte les données météo et notifie les observateurs lors de changements.
 */
public class StationMeteo implements Sujet {

    private final List<Observer> observateurs;
    private float temperature;
    private float humidite;
    private float pression;

    public StationMeteo() {
        this.observateurs = new ArrayList<>();
        this.temperature = 0;
        this.humidite = 0;
        this.pression = 0;
    }

    @Override
    public void enregistrerObservateur(Observer observer) {
        if (!observateurs.contains(observer)) {
            observateurs.add(observer);
        }
    }

    @Override
    public void supprimerObservateur(Observer observer) {
        observateurs.remove(observer);
    }

    @Override
    public void notifierObservateurs() {
        for (Observer observer : observateurs) {
            observer.actualiser(temperature, humidite, pression);
        }
    }

    /**
     * Met à jour les mesures météorologiques et notifie les observateurs.
     *
     * @param temperature nouvelle température en °C
     * @param humidite nouvelle humidité en %
     * @param pression nouvelle pression en hPa
     */
    public void setMesures(float temperature, float humidite, float pression) {
        this.temperature = temperature;
        this.humidite = humidite;
        this.pression = pression;
        notifierObservateurs();
    }

    /**
     * Retourne la liste des observateurs enregistrés.
     *
     * @return liste des noms des observateurs
     */
    public List<String> getObservateurs() {
        return observateurs.stream()
                .map(Observer::getNom)
                .toList();
    }

    /**
     * Retourne le nombre d'observateurs.
     *
     * @return nombre d'observateurs enregistrés
     */
    public int getNombreObservateurs() {
        return observateurs.size();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidite() {
        return humidite;
    }

    public float getPression() {
        return pression;
    }
}
