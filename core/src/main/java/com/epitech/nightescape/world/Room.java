package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ClockObserver;
import com.epitech.nightescape.items.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Représente une salle ou un couloir du bâtiment.
 *
 * <p>Une salle contient des PNJ, des objets et des portes. Elle réagit au
 * temps qui passe en tant qu'observateur de l'horloge
 * ({@link ClockObserver}). Aucun import libGDX.</p>
 */
public class Room implements ClockObserver {

    /** Identifiant unique de la salle (par exemple « foyer », « corridor4 »). */
    private final String id;

    /** Étage de la salle (5, 4, 3, ou -1 pour le sous-sol). */
    private final int floor;

    /** Vrai si la salle est réservée ou restreinte. */
    private final boolean restricted;

    /** Personnages présents dans la salle. */
    private final List<Npc> npcs = new ArrayList<>();

    /** Objets présents dans la salle. */
    private final List<Item> items = new ArrayList<>();

    /** Portes de la salle. */
    private final List<Door> doors = new ArrayList<>();

    /**
     * Crée une salle avec son identifiant, son étage et son statut d'accès.
     *
     * @param id         identifiant de la salle
     * @param floor      étage de la salle
     * @param restricted vrai si la salle est restreinte
     */
    public Room(String id, int floor, boolean restricted) {
        this.id = id;
        this.floor = floor;
        this.restricted = restricted;
    }

    /**
     * Donne l'identifiant de la salle.
     *
     * @return l'identifiant
     */
    public String getId() {
        return id;
    }

    /**
     * Donne l'étage de la salle.
     *
     * @return l'étage
     */
    public int getFloor() {
        return floor;
    }

    /**
     * Indique si la salle est réservée ou restreinte.
     *
     * @return vrai si la salle est restreinte
     */
    public boolean isRestricted() {
        return restricted;
    }

    /**
     * Ajoute un objet dans la salle (ignoré s'il est null).
     *
     * @param item l'objet à poser dans la salle
     */
    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * Retire un objet de la salle (par exemple quand le joueur le ramasse).
     *
     * @param item l'objet à retirer
     * @return vrai si l'objet était dans la salle
     */
    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    /**
     * Ajoute un PNJ dans la salle (ignoré s'il est null).
     *
     * @param npc le PNJ présent dans la salle
     */
    public void addNpc(Npc npc) {
        if (npc != null) {
            npcs.add(npc);
        }
    }

    /**
     * Ajoute une porte à la salle (ignorée si elle est null).
     *
     * @param door la porte de la salle
     */
    public void addDoor(Door door) {
        if (door != null) {
            doors.add(door);
        }
    }

    /**
     * Donne les objets présents dans la salle.
     *
     * @return une liste non modifiable des objets
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Donne les PNJ présents dans la salle.
     *
     * @return une liste non modifiable des PNJ
     */
    public List<Npc> getNpcs() {
        return Collections.unmodifiableList(npcs);
    }

    /**
     * Donne les portes de la salle.
     *
     * @return une liste non modifiable des portes
     */
    public List<Door> getDoors() {
        return Collections.unmodifiableList(doors);
    }

    /**
     * Fouille la salle : donne les objets qui s'y trouvent.
     * La salle n'est pas modifiée : c'est à l'appelant de retirer
     * l'objet pris avec {@link #removeItem(Item)}.
     *
     * @param player le joueur qui fouille
     * @return une copie de la liste des objets présents
     */
    public List<Item> search(Player player) {
        return new ArrayList<>(items);
    }

    /**
     * Appelée par l'horloge quand le temps avance.
     * Une salle ordinaire ne réagit à rien ; {@link MeetupRoom} redéfinit
     * cette méthode pour le rassemblement de 23h.
     *
     * @param minutes minutes écoulées depuis 19h00
     */
    @Override
    public void onTimeChanged(int minutes) {
        // Rien à faire pour une salle ordinaire.
    }
}