package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.world.SecurityDoor;

public class AdminNpc extends Npc {

    private List<String> lastLines = List.of();
    private boolean accountLocked = true;

    public AdminNpc() {
        name = "Pascal";
        present = true;
        dialogue = List.of(
            "Ah coucou ! Tu es là pour la soirée j'imagine ?",
            "Dis-moi, tu aurais deux minutes pour m'aider ?",
            "Mon compte a été bloqué hier soir à cause d'une sécurité automatique. Impossible de le débloquer avec mes codes...",
            "C'est peut être Hugo je l'ai vu bidouiller des trucs hier soir au dernier moment.",
            "Je sais qu'il y a un moyen de débloquer tout ça mais je ne sais plus comment. Surement en fouillant dans les vieux papier de l'école."
        );
    }

    public boolean restoreAccount(PasswordNote note) {
        if (note == null) {
            lastLines = List.of(
                "Tu n'as pas la procédure ? Je peux rien faire sans malheureusement. Dis-moi quand tu trouves. "
            );
            return false;
        }
        accountLocked = false;
        lastLines = List.of(
            "Tu as trouvé ? Parfait montre moi je vais débloquer tout ça !",
            "C'est bon le système de sécurité informatique devrait être éteint. Les portes et les pc ne devraient plus être verrouillés définitivement.",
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
