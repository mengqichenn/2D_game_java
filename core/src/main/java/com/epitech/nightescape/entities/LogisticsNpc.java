package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.minigames.TerminalMiniGame;
import com.epitech.nightescape.game.GameClock;

/** Tara : Accueil, TerminalMiniGame, indice clé directeur, call directeur */
public class LogisticsNpc extends Npc {

    private List<String> lastLines = List.of();
    private boolean keysRevealed = false;
    private MiniGame terminal = new TerminalMiniGame();
    private boolean terminalStarted = false;  // Vrai quand le joueur a commencé le mini-jeu de Tara.
    private boolean directorCalled = false;  // Indique si le directeur a déjà été appelé par Tara
    
    // Les mêmes instances de DirectorNpc et GameClock seront envoyées à Tara et à MasterKeyQuest pour que les deux puissent vérifier l'état d'Adrien.
    private final DirectorNpc director;
    private final GameClock clock;  
    

    public LogisticsNpc(DirectorNpc director, GameClock clock) {
        this.director = director;
        this.clock = clock;

        name = "Tara";
        present = true;
        dialogue = List.of(
            "Salut ! Tu viens d'arriver ?",
            "Vas te présenter au directeur au 5ème étage ! Il faut qu'il te note présente."
        );
    }

    public MiniGame startTerminal() {
        if (!terminalStarted) {
            terminal.start();
            terminalStarted = true;
        }
        return terminal;
    }


    public void submitTerminalAnswer(String answer) {
        terminal.submit(answer);

        if (terminal.isWon() && !keysRevealed) {
            revealBackupKeys();
        }
    }
    
    
    public void revealBackupKeys() {
        if (!terminal.isWon()){
            return;
        }

        keysRevealed = true;
        lastLines = List.of(
            "Merci pour le terminal ! Il ne me manque plus que les documents de livraison...",
            "Ils sont dans le bureau d'Adrien, au 5ème. Ils doivent être à côté de son PC.",
            "Comme je ne peux pas bouger du Hub, ça te dérangerait d'aller me les chercher ?"
        );
    }

    public boolean callDirector(DirectorNpc targetDirector, int now) {
        if (!keysRevealed || directorCalled || targetDirector == null) {
            lastLines = List.of("Tu veux que j'appelle Adrien ? Pourquoi faire ?");
            return false;
        }

        targetDirector.leaveOffice(now);
        directorCalled = true;
        lastLines = List.of(
            "Attends, j'envoie un message à Adrien pour qu'il aille chercher le colis.",
            "Il devrait en avoir pour un petit moment. Encore merci."
        );
        return true;
    }

    @Override
    public void interact(Player player) {
        if (directorCalled) {
            lastLines = List.of(
                "J'ai appelé le directeur, il doit déjà être parti."
            );
            return;
        }
        // Si les clés ont été révélées, Tara demande au joueur d'appeler le directeur pour qu'il quitte son bureau.
        if (keysRevealed) {
            askDirectorToLeave();
            return;
        }

        // Si le mini-jeu de Tara a été commencé mais pas encore gagné, elle demande au joueur de réessayer.
        if (terminalStarted && !terminal.isWon()) {
            lastLines = List.of("Réessaye encore.");
            return;
        }
    
        if (player.getInventory().has("volunteer_badge")) {
            lastLines = List.of(
                "Ah ça y est ! Tu as récupéré ton badge. Tu pourrais me donner un coup de main ?",
                "Je dois gérer les livraisons pour demain soir. J'aimerais retrouver l'heure de livraison des pizzas afin de mieux organiser la soirée.",
                "Les informations devraient être dans le fichier des suivis."
            );
            return;
        }

        lastLines = dialogue;
    }


    private void askDirectorToLeave() {
        callDirector(director, clock.getMinutesElapsed());
    }


    public List<String> getLastLines() {
        return lastLines;
    }


    @Override
    public void update(float delta) {
    }

}
