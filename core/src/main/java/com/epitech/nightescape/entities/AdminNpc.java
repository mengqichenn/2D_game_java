package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.world.SecurityDoor;


public class AdminNpc extends Npc {

    private List<String> lastLines = List.of();
    private boolean accountLocked = true;
    public static final String SECRET_WORD = "MORDOR";

    public AdminNpc() {
        name = "Pascal";
        present = true;
        dialogue = List.of(
            "Ah coucou ! Tu es là pour la soirée j'imagine ?",
            "Dis-moi, tu aurais deux minutes pour m'aider ?",
            "Mon compte a été bloqué hier soir à cause d'une sécurité automatique. Impossible de le débloquer avec mes codes...",
            "C'est peut-être Hugo je l'ai vu bidouiller des trucs hier soir au dernier moment.",
            "Je sais qu'il y a un moyen de débloquer tout ça mais je ne sais plus comment. Normalement un indice se trouve dans cette salle..."
        );
    }

    public boolean restoreAccount(PasswordNote note, String answer) {
        if (note == null) {
            lastLines = List.of(
                "Tu n'as pas la procédure ? Je ne peux rien faire sans malheureusement. Dis-moi quand tu trouves. "
            );
            return false;
        }
        if (answer == null || !SECRET_WORD.equalsIgnoreCase(answer.trim())) {
            lastLines = List.of(
                "Hmm, ce n'est pas ça ... Relis bien l'énigme du post-it."
            );
            return false;
        }
        accountLocked = false;
        lastLines = List.of(
            "Tu as trouvé ? Parfait, montre le moi. Je vais débloquer tout ça !",
            "C'est bon, le système de sécurité informatique devrait être éteint. Les portes et les pc ne devraient plus être verrouillés définitivement.",
            "Merci de ton aide !"
        );
        return true;
    }

    public boolean unlockBasement(SecurityDoor door) {
        if (accountLocked) {
            return false;
        }
        door.liftAdminLock();
        return true;
    }

    /**
     * Dit si le compte de Pascal est encore bloqué.
     *
     * @return vrai tant que le bon mot n'a pas été donné
     */
    public boolean isAccountLocked() {
        return accountLocked;
    }


    public List<String> getLastLines() {
        return lastLines;
    }

    /**
     * Pascal parle au joueur. Tant que son compte est bloqué, il redit son intro.
     * Une fois débloqué, on garde sa réplique de remerciement.
     *
     * @param player le joueur qui lui parle
     */
    @Override
    public void interact(Player player) {
        if (accountLocked) {
            // Si le joueur a résolu le bug de Thomas&Kylian, on passe les répliques de MdP
            if (player.getInventory().has("diagnostic_file")){
                lastLines = dialogue.subList(1, dialogue.size());
            } else {
                // Sinon on garde seulement la réplique d'intro
                lastLines = dialogue.subList(0, 1);
            }
        }
    }
    
    @Override
    public void update(float delta) {
        // Pascal ne bouge pas de la salle Tolkien
    }
    
}
