package com.epitech.nightescape.entities;

import java.util.List;
import com.epitech.nightescape.items.Item;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.quests.Hint;
import com.epitech.nightescape.quests.HintLevel;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.quests.Quest;

/** Bart, foyer, badge hub*/
public class OrganizerNpc extends Npc {

    private List<String> lastLines = List.of();

    public OrganizerNpc() {
        name = "Bart";
        present = true;
        dialogue = List.of(
            "J'ai tellement faim...",
            "Oh ! Tu es là. Dis, tu n'aurais pas quelque chose à grignoter ? Je te donnerai ton badge en échange ! Vois ça comme ta première grande mission au sein de l'équipe !"
        );
    }

    public VolunteerBadge trade(Item item, Player player){
        if (item == null) {
            lastLines = List.of("Il me faut un petit quelque chose pour te donner le badge !");
            return null;
        }
        VolunteerBadge badge = new VolunteerBadge();
        player.getInventory().add(badge);
        lastLines = List.of ( 
            "Tiens ton badge ! Il devrait te donner accès à certaines salles verrouillées",
            "Surtout prends en soin !",
            "Et si tu trouves d'autres gâteaux, n'hésite pas à me les ramener, je pourrais peut-être t'aider.",

            "D'ailleurs on attend encore Pon, on a retrouvé son badge dans les couloirs mais on ne l'a pas vu depuis quelques jours. Si tu le vois, n'hésite pas à me faire signe."
        );
        return badge;
    }

    public Hint giveHint(QuestLog questLog, HintLevel level) {
        Quest quest = questLog.getCurrent();
        if (quest == null ) {
            lastLines = List.of ("Il ne s'est encore rien passé, pourquoi viens-tu me voir ?");
            return null;
        }
        return quest.getHint(level);
    }

    /**
     * Bart donne un indice sur le mot de passe de Pascal.
     * Utilisé quand le joueur s'est trompé de mot.
     */
    public void hintAboutPassword() {
        lastLines = List.of(
            "Tu cherches le mot de Pascal ? Il adore Le Seigneur des Anneaux.",
            "Pense à la terre sombre où Sauron règne. Le mot fait 6 lettres."
        );
    }

    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        if (player.getInventory().has("student_badge")) {
            lastLines = List.of("Tu as des nouvelles de Pon ?");
        } else {
            lastLines = dialogue;
        }
    }

    @Override
    public void update(float delta) {
        // Bart ne bouge pas
    }
}