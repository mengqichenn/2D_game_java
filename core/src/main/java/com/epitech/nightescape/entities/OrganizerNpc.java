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

    private static final String CAKE_ID = "cake";
    private List<String> lastLines = List.of();

    /**
     * Crée Bart, l'organisateur, qui attend dans le foyer.
     */
    public OrganizerNpc() {
        name = "Bart";
        present = true;
        dialogue = List.of(
            "J'ai tellement faim...",
            "Oh ! Tu es là. Dis, tu n'aurais pas quelque chose à grignoter ? Je te donnerai ton badge en échange ! Vois ça comme ta première grande mission au sein de l'équipe !"
        );
    }

    /**
     * Bart échange un objet contre le badge de bénévole.
     *
     * @param item l'objet donné par le joueur, ou null
     * @param player le joueur
     * @return le badge donné, ou null si le joueur n'a rien à donner
     */
    public VolunteerBadge trade(Item item, Player player){
        if (item == null) {
            lastLines = List.of("Il me faut un petit quelque chose pour te donner le badge !");
            return null;
        }
        if (!CAKE_ID.equals(item.getId())) {
            lastLines = List.of(
                "Ce n'est pas ça que je veux !"
            );
            return null;
        }

        VolunteerBadge badge = new VolunteerBadge();
        player.getInventory().add(badge);
        lastLines = List.of ( 
            "Tiens ton badge ! Il devrait te donner accès à certaines salles verrouillées. Surtout prends en soin !",
            "Et si tu trouves d'autres gâteaux, n'hésite pas à me les ramener, je pourrais peut-être t'aider.",

            "D'ailleurs on attend encore Pon. On a retrouvé son badge dans les couloirs mais on ne l'a pas vu depuis quelques jours. Si tu le vois, n'hésite pas à me faire signe.",

            "Tara semble être un peu débordée, peut-être tu peux aller au hub et lui donner un coup de main ?"
        );
        return badge;
    }

    /**
     * Donne l'indice de la quête en cours, au niveau demandé.
     *
     * @param questLog le journal des quêtes
     * @param level le niveau de l'indice
     * @return l'indice, ou null s'il n'y a pas de quête en cours
     */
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

    /**
     * Donne les dernières répliques à afficher dans la boîte de dialogue.
     *
     * @return les répliques
     */
    public List<String> getLastLines() {
        return lastLines;
    }

    /**
     * Fait parler Bart : il demande des nouvelles de Pon si le joueur a le badge étudiant.
     *
     * @param player le joueur
     */
    @Override
    public void interact(Player player) {
        if (player.getInventory().has("student_badge")) {
            lastLines = List.of("Tu as des nouvelles de Pon ?");
        } else {
            lastLines = dialogue;
        }
    }

    /**
     * Met à jour à chaque image (rien à faire ici : le personnage ne bouge pas).
     *
     * @param delta le temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void update(float delta) {
        // Bart ne bouge pas
    }
}