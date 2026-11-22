package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * La copie du projet, trouvée au sous-sol (quête 8).
 */
public class ProjectCopy extends Document {

    /**
     * Crée l'objet.
     */
    public ProjectCopy() {
        super(
            "project_copy",
            "copie du projet",
            "Copie de la dernière version du projet de Pon, retrouvée sur son poste de travail au sous-sol. Elle contient le code utilisé pour gérer les accès et le matériel de la soirée.",
            "PROJET : HALLOWEEN EVENT MANAGER\n"
                + "Auteur : Pon\n"
                + "Dernière sauvegarde : veille de la soirée\n\n"
                + "OBJECTIF\n"
                + "Ce programme doit aider l'équipe à préparer et gérer la soirée Halloween à l'école.\n\n"
                + "FONCTIONNALITÉS PRÉVUES\n"
                + "- Contrôler l'éclairage des salles utilisées pour l'événement.\n"
                + "- Gérer l'ouverture et la fermeture de certaines portes.\n"
                + "- Suivre le matériel nécessaire aux activités et aux décorations.\n"
                + "- Afficher l'état général de l'installation depuis le poste technique.\n\n"
                + "ORGANISATION\n"
                + "Le système est composé de plusieurs modules : salles et équipements, accès,\n"
                + "suivi du matériel et programme central de coordination.\n\n"
                + "NOTES DE DÉVELOPPEMENT\n"
                + "Le projet devait être terminé avant le début de la soirée.\n"
                + "Plusieurs composants ont été assemblés rapidement à partir de versions différentes.\n"
                + "Hugo a participé aux modifications du module de gestion des accès.\n"
                + "Une vérification complète du système reste à faire.\n\n"
                + "Pour les erreurs présentes dans le code, consulter ErrorFile."
        );
    }

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
    // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document
    }
    
}
