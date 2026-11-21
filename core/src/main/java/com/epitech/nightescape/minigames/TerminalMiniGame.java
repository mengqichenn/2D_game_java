package com.epitech.nightescape.minigames;

import java.util.Map;
import java.util.TreeMap;

/** MiniGame terminal Tara : ls, cat, grep */

public class TerminalMiniGame implements MiniGame {
    
    private final Map<String, String> files = new TreeMap<>();
    private int step = 0;
    private String output = "";
    private boolean won = false;

    /**
     * Crée l'épreuve.
     */
    public TerminalMiniGame() {
        files.put("README.txt",
                "TERMINAL LOGISTIQUE\n"
            + "Probleme : impossible de savoir si la livraison LIV-4521 est arrivée.");

        files.put("historique.txt",
                "401  hier 22:41  tara  cat sources.csv\n"
            + "402  hier 22:58  pon   git add .\n"
            + "403  hier 23:00  pon   git commit -m \"last commit\"\n"
            + "404  hier 23:04  pon   ./deploy.sh --skip-tests\n"
            + "405  auj. 08:30  tara  ls\n"
            + "406  auj. 08:31  tara  cat suivis.csv\n"
            + "407  auj. 09:12  tara  ping fournisseur");

        files.put("prix.csv",
                "id;prix_unitaire;total\n"
            + "LIV-4517;0,15;15,00\n"
            + "LIV-4518;3,50;42,00\n"
            + "LIV-4519;1,80;43,20\n"
            + "LIV-4520;4,00;60,00\n"
            + "LIV-4521;9,50;285,00\n"
            + "LIV-4522;89,90;179,80\n"
            + "LIV-4523;0,60;30,00\n"
            + "LIV-4524;120,00;120,00");

        files.put("sources.csv",
                "id;fournisseur;ville\n"
            + "LIV-4518;DECOPRO;Marseille\n"
            + "LIV-4519;BOISSONEXPRESS;Lille\n"
            + "LIV-4520;DECOPRO;Nantes\n"
            + "LIV-4521;PIZZANOVA;Montpellier\n"
            + "LIV-4523;PAPETERIE;Montpellier\n"
            + "LIV-4524;LUMIERES;Marseille");
        
        files.put("livraisons.csv",
                "id;fournisseur;article;quantite\n"
            + "LIV-4518;DECOPRO;guirlandes;12\n"
            + "LIV-4519;BOISSONEXPRESS;jus de citrouille;24\n"
            + "LIV-4520;DECOPRO;citrouilles;15\n"
            + "LIV-4521;PIZZANOVA;pizzas;30\n"
            + "LIV-4523;PAPETERIE;affiches;50\n"
            + "LIV-4524;LUMIERES;projecteur;1");
        
        files.put("suivis.csv",
                "id;statut;heure\n"
            + "LIV-4517;ARRIVEE;17:20\n"
            + "LIV-4518;ARRIVEE;17:45\n"
            + "LIV-4519;ARRIVEE;18:05\n"
            + "LIV-4520;ARRIVEE;18:40\n"
            + "LIV-4521;ARRIVEE;19:10\n"
            + "LIV-4523;RETARD;20:00\n"
            + "LIV-4524;EN_ROUTE;20:15");
    }

    /**
     * Démarre l'épreuve.
     */
    @Override
    public void start() {
        step = 0;
        won = false;
        output = "Gestion commandes";
    }

    /**
     * Donne le texte à montrer au joueur pour l'étape en cours.
     *
     * @return le texte à afficher
     */
    @Override
    public String getPrompt() {
        if (won) {
            return output + "\n" + "Livraison trouvée";
        }
        return output;
    }

    /**
     * Envoie la réponse du joueur et fait avancer l'épreuve.
     *
     * @param answer la réponse du joueur
     */
    @Override 
    public void submit(String answer) {
        String line;
        if (answer == null) {
            line = "";
        } else {
            line = answer.trim();
        }

        String[] parts = line.split(" ", 2);

        String command = parts[0];

        String argument;
        if (parts.length > 1) {
            argument = parts[1].trim();
        } else {
            argument = "";
        }

        if (command.equals("ls")) {
            output = String.join("\n", files.keySet());
            if (step == 0) {
                step = step + 1;
            } 

        } 
        
        else if (command.equals("cat")) {
            if (argument.isEmpty()) {
                output = "cat: missing file operand";
            } else if (files.containsKey(argument)) {
                output = files.get(argument);
                if (step == 1 ) {   //&& argument.equals("suivis.csv") (à voir pour ajouter)
                    step = step + 1;
                }
            } else {
                output = "cat: " + argument + ": No such file or directory";
            }
        } 
        
        else if (command.equals("grep")) {
            if (argument.isEmpty()) {
                output = "Usage: grep PATTERN";
            } else {
                String result = "";
                for (var e : files.entrySet()) {
                    String[] lines = e.getValue().split("\n");
                    for (String fileLine : lines) {
                        if (fileLine.contains(argument)) {
                            result = result + e.getKey() + ":" + fileLine + "\n";
                        }
                    }
                }
                output = result.trim();
                if (step == 2 && output.contains("LIV-4521;ARRIVEE;19:10")) {
                    step = step + 1;
                    won = true;
                }
            } 

        }
        
        else {
            output = "bash: " + command + ": command not found";
        }
        
    }

    /**
     * Dit si l'épreuve est terminée.
     *
     * @return vrai quand l'épreuve est terminée
     */
    @Override 
    public boolean isFinished() {
        return won;
    }

    /**
     * Dit si le joueur a réussi l'épreuve.
     *
     * @return vrai si l'épreuve est réussie
     */
    @Override 
    public boolean isWon() {
        return won;
    }

}
