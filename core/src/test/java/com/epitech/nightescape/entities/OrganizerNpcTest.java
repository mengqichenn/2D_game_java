package com.epitech.nightescape.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.epitech.nightescape.items.Item;
import com.epitech.nightescape.quests.Hint;
import com.epitech.nightescape.quests.HintLevel;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.game.GameClock;

class OrganizerNpcTest {

    @Test
    void declineWithoutCandies() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();

        Item badge = bart.trade(null, player);

        assertNull(badge);
    }

    @Test
    void giveBadgeWithCandies() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();

        Item badge = bart.trade(new FakeItem(), player);

        assertNotNull(badge);
    }

    @Test
    void noQuestNoHint() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();
        GameClock clock = new GameClock();
        QuestLog questLog = new QuestLog(player, clock);

        Hint hint = bart.giveHint(questLog, HintLevel.VAGUE);

        assertNull(hint);
    }

    @Test
    void hintCurrentQuest() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();
        GameClock clock = new GameClock();
        QuestLog questLog = new QuestLog(player, clock);

        questLog.getAvailable().get(0).start(); // /!\ A changer plus tard 

        Hint hint = bart.giveHint(questLog, HintLevel.VAGUE);

        assertNotNull(hint);
        assertEquals(HintLevel.VAGUE, hint.getLevel());
    }
    
}
