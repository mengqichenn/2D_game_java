package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.minigames.CodeBugMiniGame;

public class PrankNpc extends Npc {
    
    private List<String> lastLines = List.of();
    private MiniGame bugGame = new CodeBugMiniGame();
    private boolean easterEggTriggered = false;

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
    
    public boolean isEasterEggTriggered() {
        return easterEggTriggered;
    }

    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        if (bugGame.isWon()) {
            easterEggTriggered = true;
            lastLines = List.of(
                "Kylian : Enfin ! Merci. On va enfin pouvoir se concentrer sur TinyMB !",
                "Thomas : Oui et Pon va pouvoir continuer sur ce qu'il faisait aussi.",
                "Kylian : C'est vrai qu'on va pouvoir arrêter de l'embêter, en plus Hugo avait l'air de le surveiller, le pauvre.",
                "Thomas : Et encore ! Ça fait deux jours qu'on ne l'a pas vu, il doit être concentré sur son travail.",
                "Kylian : Bon il faut qu'on reprenne. Pascal nous avait appelé à cause du blocage de son compte. Si tu peux aller l'aider dans la salle Tolkien, ça nous ferait gagner du temps.",
                "Thomas : D'ailleurs faut qu'on lance le diapo. Et quoi de mieux que d'afficher Hugo..."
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
