package com.epitech.nightescape.entities;

import java.util.List;

public class DirectorNpc extends Npc{

    private int awayFrom = -1;
    private int awayDuration = 40;
    private int backDuration = 20;
    private boolean visited = false;
    private boolean candyGiven = false;

    private List<String> lastLines = List.of();
    
    public DirectorNpc() {
        name = "Adrien";
        present = true;
        dialogue = List.of(
            "Bonsoir ! Tu es bien là pour l'organisation de la soirée ?",
            "Parfait je te note présent ! Prend ces bonbons, c'est un petit cadeau pour nous aider.",
            "Tu peux aller voir Bart ? Il doit avoir ton badge.", 
            "Bon courage, et encore merci !"
        );
    }
    
    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        if (giveCandy(player)) {
            lastLines = dialogue;
        } else {
            lastLines = List.of (
                "Tu es déjà venu, je n'ai plus rien à te donner !"
            );
        }
    }
    
    @Override
    public void update(float delta) {}

    public void leaveOffice(int now) {
        awayFrom = now;
        present = false;
        visited = false;
    }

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

    public void markVisited() {
        visited = true;
    }

    public boolean giveCandy(Player player) {
        if (candyGiven) {
            return false;
        }

        candyGiven = true;
        return true;
    }
}
