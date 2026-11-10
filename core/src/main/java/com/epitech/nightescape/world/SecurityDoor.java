package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Player;

/**
 * Porte du sous-sol (couloir de l'étage 3).
 *
 * <p>Le joueur ne passe que si les trois conditions sont réunies :</p>
 * <ol>
 *   <li>il a le {@code VolunteerBadge}, la {@code MasterKey}, le
 *       {@code PasswordNote} et le {@code DiagnosticFile} ;</li>
 *   <li>Pascal a levé le verrou administratif ({@code adminLock == false}) ;</li>
 *   <li>il est 23h ou plus : le couloir n'est plus surveillé
 *       ({@code corridorWatched == false}).</li>
 * </ol>
 */
public class SecurityDoor extends Door {

    /** Vrai tant que Pascal n'a pas levé le verrou administratif. */
    private boolean adminLock = true;

    /** Vrai tant que Hugo surveille le couloir (jusqu'à 23h). */
    private boolean corridorWatched = true;

    /**
     * Crée la porte du sous-sol.
     *
     * @param id       identifiant de la porte
     * @param leadsTo  salle de destination (le sous-sol)
     */
    public SecurityDoor(String id, Room leadsTo) {
        // TODO : adapter l'appel au constructeur réel de Door
<<<<<<< HEAD
        super(id, leadsTo, true, true,null);
=======
        super(id, leadsTo, true, false, null);
>>>>>>> 933c1bffbcb78690eb30b900dc00d0361363b43b
    }

    /**
     * Lève le verrou administratif (appelée par Pascal).
     */
    public void liftAdminLock() {
        // TODO : adminLock = false
    }

    /**
     * Met à jour la surveillance du couloir (appelée par MeetupRoom à 23h).
     *
     * @param watched vrai si Hugo surveille encore le couloir
     */
    public void setCorridorWatched(boolean watched) {
        // TODO : corridorWatched = watched
    }

    /**
     * Indique si le joueur peut passer.
     *
     * @param player le joueur qui essaie de passer
     * @return vrai si les 3 conditions de la classe sont réunies
     */
    @Override
    public boolean canPass(Player player) {
        // TODO : 4 objets + adminLock == false + corridorWatched == false
        return false;
    }
}
