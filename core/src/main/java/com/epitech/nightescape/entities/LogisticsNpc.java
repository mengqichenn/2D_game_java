package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.minigames.TerminalMiniGame;

/** Tara : Accueil, TerminalMiniGame, indice clé directeur, call directeur */
public class LogisticsNpc extends Npc {

    private List<String> lastLines = List.of();
    private boolean keysRevealed = false;
    private MiniGame terminal = new TerminalMiniGame();

    public LogisticsNpc() {
        name = "Tara";
        present = true;
        dialogue = List.of(
            "Salut ! Tu viens d'arriver ?",
            "Vas te présenter au directeur ! Il faut qu'il te note présente."
        );
    }

    public MiniGame startTerminal() {
        return terminal;
    }

    public void revealBackupKeys() {
        keysRevealed = true;
        lastLines = List.of(
            "Merci pour le terminal ! Il me manque plus que les documents de livraison...",
            "Ils sont dans le bureau d'Adrien, au 5ème. Ils doivent être à côté des clés de secours.",
            "Comme je peux pas bouger du Hub, ça te dérangerait d'aller me les chercher ?"
        );
    }

    public boolean callDirector(DirectorNpc director, int now) {
        if (!keysRevealed) {
            lastLines = List.of("Tu veux que j'appelle Adrien ? Pourquoi faire ?");
            return false;
        }

        director.leaveOffice(now);
        lastLines = List.of(
            "Attends j'envoie un message à Adrien pour qu'il aille chercher le colis.",
            "Il devrait en avoir pour un petit moment. Encore merci."
        );
        return true;
    }

    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        lastLines = dialogue;
    }

    @Override
    public void update(float delta) {
    }

}
