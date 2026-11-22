package com.epitech.nightescape.entities;

import java.util.List;

/**
 * Adrien, le directeur, présent dans son bureau au départ.
 * Il quitte son bureau pour une durée limitée (il écoute l'horloge du jeu),
 * ce qui laisse le joueur prendre la clé maître.
 */
public class DirectorNpc extends Npc{

    private int awayFrom = -1;
    private int awayDuration = 40;
    private int backDuration = 20;
    private boolean visited = false;
    private boolean candyGiven = false;

    private List<String> lastLines = List.of();
    
    /**
     * Crée Adrien, le directeur, présent dans son bureau au départ.
     */
    public DirectorNpc() {
        name = "Adrien";
        present = true;
        dialogue = List.of(
            "Bonsoir ! Tu es bien là pour l'organisation de la soirée ?",
            "Parfait je te note présente.",
            "Tu peux aller voir Bart pour récupérer ton badge. Il devrait être dans le foyer.",
            "On se rassemblera avec tout le monde vers 21h dans la salle MeetUp pour communiquer encore quelques détails.",
            "Bon courage, et encore merci !"
        );
    }
    
    /**
     * Donne les dernières répliques à afficher dans la boîte de dialogue.
     *
     * @return les répliques
     */
    public List<String> getLastLines() {
        return lastLines;
    }

    /**
     * Fait parler Adrien selon l'avancement du joueur.
     *
     * @param player le joueur
     */
    @Override
    public void interact(Player player) {
        if (visited) {
            lastLines = List.of (
                "Ça se passe bien pour l’instant ?"
            );
        } else {
            lastLines = dialogue;
        }
    }
    
    /**
     * Met à jour à chaque image (rien à faire ici : Adrien ne bouge pas tout seul).
     *
     * @param delta le temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void update(float delta) {}

    /**
     * Adrien quitte son bureau pour une durée limitée.
     *
     * @param now l'heure actuelle, en minutes depuis 19h00
     */
    public void leaveOffice(int now) {
        awayFrom = now;
        present = false;
        visited = false;
    }

    /**
     * Fait revenir Adrien dans son bureau quand son absence est terminée.
     *
     * @param minutes le nombre de minutes écoulées depuis 19h00
     */
    @Override
    public void onTimeChanged(int minutes) {
        if (awayFrom < 0){
            return;
        }
        if (!present) {
            if (minutes >= awayFrom + awayDuration) {
                present = true;
            }
            return;
        }
        if (visited) {
            return;
        }

        int leaveAgain = awayFrom + awayDuration + backDuration;

        if (minutes >= leaveAgain) {
            leaveOffice(leaveAgain);
        }
    }

    /**
     * Note que le joueur a été présenté à Adrien : il ne repartira plus automatiquement.
     */
    public void markVisited() {
        visited = true;
    }

    /**
     * Le joueur donne un bonbon à Adrien (une seule fois).
     *
     * @param player le joueur
     * @return vrai si le bonbon est accepté
     */
    public boolean giveCandy(Player player) {
        if (candyGiven) {
            return false;
        }

        candyGiven = true;
        return true;
    }
}
