package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.entities.DirectorNpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Le journal de quêtes.
 * Crée les neuf quêtes dans l'ordre, donne la quête en cours
 * et celles qui sont disponibles.
 */
public class QuestLog {
    private List<Quest> quests = new ArrayList<>();
    private Player player;
    private GameClock clock;


    /**
     * créer un journal de quêtes pour le joueur, en initialisant les quêtes disponibles
     * @param player le joueur pour lequel le journal de quêtes est créé
     * @param clock l'horloge du jeu
     * @param director le directeur
     */
    public QuestLog(Player player, GameClock clock, DirectorNpc director) {
        this.player = player;
        this.clock = clock;

        // création des quêtes et de leurs prérequis
        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, director);
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);
        PascalAccountQuest pascalAccountQuest = new PascalAccountQuest(diversionQuest);
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);
        FindPonQuest findPonQuest = new FindPonQuest(basementAccessQuest);
        FinalDefenseQuest finalDefenseQuest = new FinalDefenseQuest(findPonQuest);
        

        // ajout des quêtes à la liste des quêtes du journal        
        quests.add(volunteerBadgeQuest);
        quests.add(terminalQuest);
        quests.add(masterKeyQuest);
        quests.add(activityLogsQuest);
        quests.add(diversionQuest);
        quests.add(pascalAccountQuest);
        quests.add(basementAccessQuest);
        quests.add(findPonQuest);
        quests.add(finalDefenseQuest);

    }

    /**
     * Donne toutes les quêtes du journal.
     *
     * @return les quêtes dans l'ordre de l'histoire (liste en lecture seule)
     */
    public List<Quest> getQuests() {
        return Collections.unmodifiableList(quests);
    }

    /**
     * récupérer la quête en cours
     * @return la quête en cours, ou null si aucune quête en cours
     */
    public Quest getCurrent() {
        for (Quest quest : quests) {
            if (quest.state instanceof InProgress) {
                return quest;
            }
        }
        return null;
    }


    /**
     * récupérer la liste des quêtes disponibles pour le joueur
     * @return la liste des quêtes disponibles
     */
    public List<Quest> getAvailable() {
        List<Quest> availableQuests = new ArrayList<>();

        if (getCurrent() != null) {
            return availableQuests;             // si une quête est en cours, aucune autre quête n'est disponible
        }
        for (Quest quest : quests) {
            if (quest.isAvailable(player, clock)) {
                availableQuests.add(quest);
            }
        }
        return availableQuests;
    }


    /**
     * démarrer une quête si elle est disponible et aucune autre quête n'est en cours
     * @param quest la quête à démarrer
     * @return true si la quête a été démarrée, false sinon
     */
    public boolean start(Quest quest) {
        if (quest == null || !quests.contains(quest) || getCurrent() != null) {
            return false; 
        }

        return quest.start(player, clock);
    }


    /**
     * compléter la quête en cours en appelant la méthode complete(Quest quest) de la classe Quest
     * @param quest la quête à compléter
     */
    public void complete(Quest quest) {
        Quest currentQuest = getCurrent();

        if (quest == null || quest != currentQuest) {
            return; // ne peut compléter que la quête en cours
        }

        quest.complete(player);
    }
    
}
