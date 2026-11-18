package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.minigames.CodeBugMiniGame;

public class PrankNpc extends Npc {
    
    private List<String> lastLines = List.of();
    private MiniGame bugGame = new CodeBugMiniGame();

    public PrankNpc() {
        name = "Thomas & Kylian";
        present = true;
        dialogue = List.of(
            "Thomas : Ah, tu tombes bien ! On prépare la dernière activité de la soirée.",
            "Kylian : Enfin, on essaie. Notre programme compte n'importe quoi depuis une heure.",
            "Thomas : Kylian est persuadé que c'est la boucle. Moi j'ai plus d'idée.",
            "Kylian : Tu veux bien regarder ? À deux on tourne en rond."
        );
    }

    public MiniGame startBugGame() {
        return bugGame;
    }

    public boolean startDiversion() {
        if (!bugGame.isWon()) {
            lastLines = List.of(
                "Thomas : Plus tard ! On a un programme à réparer."
            );
            return false;
        }

        lastLines = List.of(
            "Kylian : On a branché les enceintes du 5ème ce matin. On va mettre du Michael Jackson à fond.",
            "Thomas : Hugo va quitter ses écrans en courant, il déteste ça.",
            "Kylian : Je vais lancer...",
            "Thomas : Le PC du fond est libre. Vas-y, ça va pas durer."
        );
        return true;
    }

    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        if (bugGame.isWon()) {
            lastLines = List.of(
                "Kylian : Enfin ! Merci.",
                "Thomas : On va enfin pouvoir se concentrer sur TinyMB !",
                "Kylian : Oui et Pon va pouvoir se concentrer sur ce qu'il faisait aussi.",
                "Thomas : C'est vrai on va pouvoir arrêter de l'embêter, en plus Hugo avait l'air de le surveiller le pauvre.",
                "Kylian : Et encore ! Ça fait deux jours qu'on ne l'a pas vu, il doit être concentré sur son travail."
            );
        } else {
            lastLines = dialogue;
        }
    }

    @Override
    public void update(float delta) {
        // Thomas & Kylian ne bouge pas
    }
}
