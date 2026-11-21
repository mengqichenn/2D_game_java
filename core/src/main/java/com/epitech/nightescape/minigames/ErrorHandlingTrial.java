package com.epitech.nightescape.minigames;

import java.util.List;

/** Epreuve 3 : réagir à une entrée incorrecte. */
public class ErrorHandlingTrial extends Trial {

    /**
     * Crée l'épreuve.
     */
    public ErrorHandlingTrial() {
        super(
            "Le système attend un numéro de réponse, et reçoit le mot « trois ».\n\n"
                + "Que doit-il faire ?",
            List.of(
                "S'arrêter sur une erreur, c'est au joueur de faire attention",
                "Vérifier l'entrée avant de la convertir, et redemander",
                "La convertir quand même et continuer avec le résultat obtenu",
                "L'ignorer sans rien dire et passer à la suite"
            ),
            1
        );
    }
    
}
