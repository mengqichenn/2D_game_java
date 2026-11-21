package com.epitech.nightescape.minigames;

import java.util.List;

/** Épreuve 1 : repérer l'erreur dans une fonction. */
public class FunctionBugTrial extends Trial {

    /**
     * Crée l'épreuve.
     */
    public FunctionBugTrial() {
        super(
            "Cette fonction doit dire si une liste est vide.\n\n"
                + "1  boolean estVide(List<String> liste) {\n"
                + "2      if (liste.size() > 0) {\n"
                + "3          return true;\n"
                + "4      }\n"
                + "5      return false;\n"
                + "6  }\n\n"
                + "Quel est le problème ?",
            List.of(
                "Une variable n'est jamais initialisée",
                "La boucle ne s'arrête jamais",
                "La condition est inversée",
                "Il manque un return"
            ),
            2
        );
    }
}
