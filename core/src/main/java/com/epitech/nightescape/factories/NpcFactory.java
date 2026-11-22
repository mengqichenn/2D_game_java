package com.epitech.nightescape.factories;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.AdminNpc;
import com.epitech.nightescape.entities.PrankNpc;
import com.epitech.nightescape.entities.AntagonistNpc;
import com.epitech.nightescape.entities.CaptiveNpc;
import com.epitech.nightescape.entities.CameoNpc;

/**
 * Fabrique simple des PNJ : crée un PNJ à partir de son identifiant
 * (par exemple « bart », « tara », « hugo »).
 */
public class NpcFactory {

    private final GameClock clock;
    private final DirectorNpc director;
    

    /**
     * Crée la fabrique de personnages.
     *
     * @param clock l'horloge du jeu
     * @param director Adrien, le directeur
     */
    public NpcFactory(GameClock clock, DirectorNpc director) {
        this.clock = clock;
        this.director = director;
    }
    
    /**
     * Crée le personnage correspondant à l'identifiant donné.
     *
     * @param id l'identifiant
     * @return le personnage créé
     */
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
        case "thomas_kylian":
             return new PrankNpc();
        case "hugo":
            return new AntagonistNpc();
        case "pon":
            return new CaptiveNpc();
        case "christophe":
            return CameoNpc.christophe();
        case "mengqi":
            return CameoNpc.mengqi();
        case "meryeme":
            return CameoNpc.meryeme();
        case "lea":
            return CameoNpc.lea();
        default:
            throw new IllegalArgumentException("Unknown NPC : " + id);
    
      }
    }

}