package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.items.Item;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class QuestTest {

    private static class TestQuest extends Quest {

        TestQuest(){
            // Constructeur par défaut, pour les quêtes sans récompense
        }

        TestQuest(Item reward) {
            rewards.add(reward);
            // Constructeur pour les quêtes avec récompense
        }
    }
    
    private static class TestItem extends Item {
        TestItem() {
            super("test_item", "Objet de test","Un objet créé pour les tests.");
        }

        @Override
        public void use(Player player) {
            // une méthode qui ne fait rien 
        }
    }

    /**
     * Teste si une quête sans prérequis est disponible
     */
    @Test
    void questWithoutPrerequisitesIsAvailable() {
        TestQuest quest = new TestQuest();
        assertTrue(quest.isAvailable(new Player(), new GameClock()));
    }


    /**
     * Teste si une quête déjà commencée n'est plus disponible
     */
    @Test
    void startedQuestIsNotAvailable() {
        TestQuest quest = new TestQuest();
        assertTrue(quest.start(new Player(), new GameClock()));

        assertFalse(quest.isAvailable(new Player(), new GameClock()));
    }


    /**
     * Teste si une quête avec un prérequis non terminé n'est pas disponible
     */
    @Test
    void prerequisiteMustBeCompleted() {
        TestQuest prerequisite = new TestQuest();  // Crée une quête prérequise
        TestQuest quest = new TestQuest();  // Crée la quête à démarrer
        quest.prerequisites.add(prerequisite);

        Player player = new Player();
        GameClock clock = new GameClock();

        assertFalse(quest.isAvailable(player, clock)); // La quête n'est pas disponible au début

        prerequisite.complete(player);
        assertTrue(quest.isAvailable(player, clock));  // La quête devient disponible après avoir complété le prérequis
    }



    /**
     * Teste si une quête ne peut pas être démarrée tant que ses prérequis ne sont pas complétés
     */
    @Test
    void cannotStartUntilPrerequisitesCompleted() {

        TestQuest prerequisite = new TestQuest();  // Crée une quête prérequise
        TestQuest quest = new TestQuest();  // Crée la quête à démarrer
        quest.prerequisites.add(prerequisite);

        Player player = new Player();
        GameClock clock = new GameClock();

        assertFalse(quest.start(player, clock)); // Le prérequis n'est pas complété

        prerequisite.complete(player); // Le prérequis est complété
        assertTrue(quest.start(player, clock)); // La quête peut maintenant être démarrée
    }


    /**
     * Test si une quête complétée est bien marquée comme terminée
     */
    @Test
    void completeQuestIsDone() {
        TestQuest quest = new TestQuest();
        
        quest.complete(new Player());
        
        assertTrue(quest.isDone()); 

        // rappelle pour revérifier
        quest.complete(new Player());
        assertTrue(quest.isDone()); 
    }

    /**
     * Teste si l'indice renvoyée correspondant au niveau demandé
     */
    @Test
    void getHintReturnsHintForRequestedLevel() {
        TestQuest quest =  new TestQuest();
        quest.hints.add(new Hint(HintLevel.VAGUE, "Indice vague"));
        quest.hints.add(new Hint(HintLevel.PRECISE, "Indice précis"));
        quest.hints.add(new Hint(HintLevel.ACTION, "Action à faire"));


        assertEquals("Indice vague", quest.getHint(HintLevel.VAGUE).getText());
        assertEquals("Indice précis", quest.getHint(HintLevel.PRECISE).getText());
        assertEquals("Action à faire", quest.getHint(HintLevel.ACTION).getText());
    }


    @Test
    void getHintReturnsNullWhenNoHint() {
        TestQuest quest = new TestQuest(); // Crée une quête sans indices

        assertNull(quest.getHint(HintLevel.ACTION)); // Retourne null car aucun indice n'est disponible
    }


    /**
     * Test si la quête complétée 2 fois ne double pas les récompenses
     */
    @Test
    void completingQuestTwiceDoesNotDoubleRewards() {
        TestItem reward = new TestItem();
        TestQuest quest = new TestQuest(reward);
        Player player = new Player();

        quest.complete(player);
        assertTrue(player.getInventory().has(reward.getId()));

        quest.complete(player); // Complète la quête une deuxième fois

        player.getInventory().remove(reward);

        assertFalse(player.getInventory().has(reward.getId()));
    }
}