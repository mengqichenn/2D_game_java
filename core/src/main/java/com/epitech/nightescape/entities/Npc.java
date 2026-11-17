package com.epitech.nightescape.entities;

import java.util.List;

import com.epitech.nightescape.commands.Command;
import com.epitech.nightescape.game.ClockObserver;
import com.epitech.nightescape.quests.Quest;
import com.epitech.nightescape.world.Room;

/** NPC présent dans une salle */
public abstract class Npc extends Character implements ClockObserver {

    protected List<String> dialogue;
    protected Quest quest;
    protected boolean present;

    /** Déclenchement intéraction Player-NPC */
    public abstract void interact(Player player);


    /** Les répliques à afficher après la dernière interaction (une par entrée). */
    public abstract List<String> getLastLines();

    /** Déplacement NPC dans autre salle */
    public void moveTo(Room room) {
        // TODO jour 3
    }

    /** Indique si NPC présent */
    public boolean isPresent() {
        return present;
    }

    /** Renvoie les actions proposées */
    public List<Command> getActions(Player player) {
        return List.of();
    }

    /** Affichage dialogue: 1 ligne par entrée */
    public List<String> getDialogue() {
        return dialogue;
    }

    /** Gestion time pour DirectorNpc */
    @Override
    public void onTimeChanged(int minutes) {
        // TODO jour 5
    }
}