package com.epitech.nightescape.factories;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.AdminNpc;

/**
 * Fabrique simple des PNJ : crée un PNJ à partir de son identifiant
 * (par exemple « bart », « tara », « hugo »).
 */
public class NpcFactory {

    private final GameClock clock;
    private final DirectorNpc director;
    

    public NpcFactory(GameClock clock, DirectorNpc director) {
        this.clock = clock;
        this.director = director;
    }
    
    public Npc createNpc(String id) {
      if(id == null){
        throw new IllegalArgumentException("NPC ID cannot be null");
      }

      switch (id.toLowerCase().trim()){
        case "adrien":
            return director;
        case "tara":
            return new LogisticsNpc(director, clock);
        case "bart":
            return new OrganizerNpc();
        case "pascal":
            return new AdminNpc();
        default:
            throw new IllegalArgumentException("Unknown NPC : " + id);
      }
    }

}