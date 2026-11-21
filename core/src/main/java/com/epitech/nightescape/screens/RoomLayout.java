package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Les DONNÉES d'une salle : image de fond, obstacles, zones d'interaction et sorties.
 * Aucune logique de jeu ici, seulement des coordonnées (monde 1920 x 1080,
 * origine en bas à gauche).
 *
 * <p>Chaque salle est construite dans son propre fichier
 * ({@link HubLayout}, {@link OpenSpaceLayout}, {@link FoyerLayout}).</p>
 */
public class RoomLayout {

    /** Le joueur passe derrière l'overlay du bureau du hub au-dessus de cette hauteur. */
    public static final float PC_DESK_BACK_Y = 230;

    /** Décalage de profondeur des PNJ : au-dessus, le joueur passe derrière eux. */
    public static final float NPC_DEPTH_OFFSET = 30;

    /** Chemin de l'image de fond (dossier assets). */
    private final String background;

    /** Les obstacles de la salle. */
    private final CollisionLayer collisions = new CollisionLayer();

    /** Les sorties de la salle. */
    private final List<RoomExit> exits = new ArrayList<>();

    /** Zone devant une porte verrouillée, ou null. */
    private Rectangle doorZone;

    /** Zone où se trouve le bonbon, ou null. */
    private Rectangle itemZone;

    /** Zone où se trouve le gâteau, ou null. */
    private Rectangle cakeZone; 

    /** Zone où on dessine le gâteau, ou null */
    private Rectangle cakeDrawBounds;

    /** Zone devant la carte à agrandir (salle Tolkien), ou null. */
    private Rectangle mapZone;

    /** Zone devant le PC du Meetup (mini-jeu du bug), ou null. */
    private Rectangle bugPcZone;

    /** Image dessinée par-dessus le joueur, ou null. */
    private String foreground;

    /** Zone où on dessine la clé MasterKey, ou null. */
    private Rectangle masterKeyDrawBounds;

    /** Zone où se trouve la clé MasterKey, sur le bureau d'Adrien. */
    private Rectangle masterKeyZone;

    /** Zone où se trouve l'ordinateur dans TvRoom, ou null. */
    private Rectangle computerZone;

    /** Les meubles devant lesquels le joueur peut passer derrière (tables du Foyer). */
    private final List<FrontLayer> frontLayers = new ArrayList<>();

    /** Les PNJ présents dans la salle (zone pour leur parler + image). */
    private final List<NpcSpot> npcs = new ArrayList<>();

    /** Échelle du joueur dans cette salle (1 = taille normale). */
    private float playerScale = 1f;




    /**
     * @param background chemin de l'image de fond (dossier assets)
     */
    public RoomLayout(String background) {
        this.background = background;
    }

    /**
     * Ajoute une sortie à la salle.
     *
     * @param exit la sortie à ajouter
     */
    public void addExit(RoomExit exit) {
        exits.add(exit);
    }

    /** @param zone la zone devant la porte verrouillée */
    public void setDoorZone(Rectangle zone) {
        this.doorZone = zone;
    }

    /** @param zone la zone où se trouve le bonbon */
    public void setItemZone(Rectangle zone) {
        this.itemZone = zone;
    }

    /** @param zone la zone où se trouve le gâteau */
    public void setCakeZone(Rectangle zone) {
        this.cakeZone = zone; 
    }

    /**@param bounds la zone où on dessine le gâteau */
    public void setCakeDrawBounds(Rectangle bounds) {
        this.cakeDrawBounds = bounds;
    }

    /** @param zone la zone devant la carte à agrandir */
    public void setMapZone(Rectangle zone) {
        this.mapZone = zone;
    }

    /**
     * Définit la zone devant le PC du Meetup, où le joueur lance le mini-jeu du bug.
     *
     * @param zone la zone d'interaction
     */
    public void setBugPcZone(Rectangle zone) {
        this.bugPcZone = zone;
    }

    /** @param path image dessinée par-dessus le joueur (ex. le bureau PC du hub) */
    public void setForeground(String path) {
        this.foreground = path;
    }

    
    /** @param bounds la zone où on dessine la clé MasterKey */
    public void setMasterKeyDrawBounds(Rectangle bounds) {
        this.masterKeyDrawBounds = bounds;
    }

    /** @param zone la zone où se trouve la clé MasterKey */
    public void setMasterKeyZone(Rectangle zone) {
        this.masterKeyZone = zone;
    }


    /**
     * Définit la zone où se trouve l'ordinateur dans la salle TvRoom.
     * @param zone la zone où se trouve l'ordinateur
     */
    public void setComputerZone(Rectangle zone) {
        this.computerZone = zone;
    }


    /**
     * Ajoute un meuble que le joueur peut passer derrière.
     *
     * @param image  image transparente du meuble seul (dossier assets)
     * @param depthY le joueur est derrière quand ses pieds sont au-dessus de cette hauteur
     */
    public void addFrontLayer(String image, float depthY) {
        frontLayers.add(new FrontLayer(image, depthY));
    }

    /** @param npc un PNJ à placer dans la salle */
    public void addNpc(NpcSpot npc) {
        npcs.add(npc);
    }

    /** @return l'image de premier plan, ou null si la salle n'en a pas */
    public String getForeground() {
        return foreground;
    }

    /** @return les meubles devant lesquels le joueur peut passer derrière */
    public List<FrontLayer> getFrontLayers() {
        return frontLayers;
    }

    /** @return le chemin de l'image de fond (dossier assets) */
    public String getBackground() {
        return background;
    }

    /** @return les obstacles de la salle */
    public CollisionLayer getCollisions() {
        return collisions;
    }

    /** @return les sorties de la salle */
    public List<RoomExit> getExits() {
        return exits;
    }

    /** @return la zone devant la porte verrouillée, ou null si la salle n'en a pas */
    public Rectangle getDoorZone() {
        return doorZone;
    }

    /** @return la zone où se trouve le bonbon, ou null si la salle n'en a pas */
    public Rectangle getItemZone() {
        return itemZone;
    }

    /** @return la zone où se trouve le gâteau, ou null si la salle n'en a pas  */
    public Rectangle getCakeZone() {
        return cakeZone;
    }

    /** @return la zone où on dessine le gâteau, ou null si la salle n'en a pas */
    public Rectangle getCakeDrawBounds() {
        return cakeDrawBounds;
    }

    /** @return la zone devant la carte à agrandir, ou null si la salle n'en a pas */
    public Rectangle getMapZone() {
        return mapZone;
    }

    /** @return la zone devant le PC du Meetup (mini-jeu du bug), ou null si la salle n'en a pas */
    public Rectangle getBugPcZone() {
        return bugPcZone;
    }

    /** @return les PNJ de la salle (liste vide s'il n'y en a pas) */
    public List<NpcSpot> getNpcs() {
        return npcs;
    }


    /** @return la zone où on dessine la clé MasterKey, ou null si la salle n'en a pas */
    public Rectangle getMasterKeyDrawBounds() {
        return masterKeyDrawBounds;
    }

    /** @return la zone où se trouve la clé MasterKey, ou null si la salle n'en a pas */
    public Rectangle getMasterKeyZone() {
        return masterKeyZone;
    }

    /**
     * @return la zone où se trouve l'ordinateur dans la salle TvRoom, ou null si la salle n'en a pas
     */
    public Rectangle getComputerZone() {
        return computerZone;
    }

    
    /** @return l'échelle du joueur dans cette salle (1 = taille normale) */
    public float getPlayerScale() {
        return playerScale;
    }

    /**
     * Règle la taille du joueur dans cette salle.
     *
     * @param scale l'échelle du joueur (1 = taille normale)
     */
    public void setPlayerScale(float scale) {
        this.playerScale = scale;
    }

}
