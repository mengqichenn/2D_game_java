package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.minigames.FinalDefenseMiniGame;

public class AntagonistNpc extends Npc {

    private List<String> lastLines = List.of();
    private MiniGame finalDefense = new FinalDefenseMiniGame();
    
    /**
     * Crée Hugo : il n'est pas là au départ, il arrive au sous-sol plus tard.
     */
    public AntagonistNpc() {
        name = "Hugo";
        present = false;
        dialogue = List.of(
            "Tu as lu les traces, c'est ça ?",
            "Ce système est instable depuis des jours. Quelqu'un devait s'en occuper.",
            "Et ça n'allait sûrement pas être Pon. Il en est incapable de toute façon."
        );
    }

    /**
     * Fait arriver Hugo au sous-sol.
     */
    public void arrive() {
        present = true;
        lastLines = List.of(
            "Tu n'aurais jamais dû venir ici."
        );
    }

    /**
     * Donne la réponse de Hugo quand le joueur parle de Pon.
     *
     * @return la réponse de Hugo
     */
    public String reactToPonMention() {
        return "Pon ? Pon a fait n’importe quoi avec ce projet. Qui t’a parlé de Pon ? Il est... il va bien.";
    }

    /**
     * Prépare les répliques de Hugo quand il affronte le joueur avant la défense finale.
     *
     * @param player le joueur
     */
    public void confront(Player player) {
        lastLines = List.of(
            "Tu n'aurais jamais dû venir ici.",
            "Tu as tout lu : les fichiers, le message de Pon... Tu veux savoir pourquoi je l'ai enfermé ?",
            "Regarde son code ! C'est entièrement vibe codé ! Il ne sait même pas ce qui est écrit !",
            "C'est lui qui a fait planter le système !",
            "C'est pour ça que j'ai tout vérifié hier. Et que je l'ai enfermé ici !",
            "Je ne l'ai pas bloqué ici indéfiniment. Il faut juste qu'il réussisse la défense de son code.", 
            "Ce qu'il n'arrive pas à faire depuis qu'il est là...",
            "Comme tu as découvert ce qui se passait, je peux accepter si tu réponds à sa place.",
            "Vas-y, mais tu as intérêt à avoir tout juste sinon..."
        );
    }

    /**
     * Donne le mini-jeu de la défense finale.
     *
     * @return le mini-jeu de la défense finale
     */
    public MiniGame startFinalDefense() {
        return finalDefense;
    }

    /**
     * Prépare les aveux de Hugo après la victoire du joueur.
     */
    public void confess() {
        lastLines = List.of(
            "Ok, ok. Je vais dire la vérité.",
            "J'avais modifié le système moi aussi. Deux semaines avant. Je savais que certaines parties tenaient avec des bouts de ficelle.",
            "Quand tout s'est verrouillé, j'ai paniqué. Appeler quelqu'un, c'était devoir tout expliquer.",
            "Alors je l'ai laissé là. Je me suis dit que je trouverais avant le matin."
        );
    }


    /**
     * Hugo réagit quand le joueur échoue à la défense finale.
     */
    public void failDefense() {
        lastLines = List.of(
            "Faux. Tu vois ? Personne ne sort d'ici ce soir."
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
     * Fait parler Hugo : il ne dit rien tant qu'il n'est pas arrivé.
     *
     * @param player le joueur
     */
    @Override
    public void interact(Player player) {
        if (!present) {
            return;
        }
        lastLines = dialogue;
    }

    @Override
    public void update(float delta) {}

}
