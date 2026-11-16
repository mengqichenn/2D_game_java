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
 * ({@link HubRoom}, {@link OpenSpaceRoom}, {@link FoyerRoom}).</p>
 */
public class RoomLayout {

    /** Le joueur passe derrière l'overlay du bureau du hub au-dessus de cette hauteur. */
    public static final float PC_DESK_BACK_Y = 230;

    /** Décalage de profondeur de Bart : au-dessus, le joueur passe derrière lui. */
    public static final float BART_DEPTH_OFFSET = 30;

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

    /** Zone où se tient Bart, ou null. */
    private Rectangle bartZone;

    /** Image dessinée par-dessus le joueur, ou null. */
    private String foreground;

    /** Zone où se trouve Adrien dans son bureau, ou null. */
    private Rectangle adrienZone;

    /** Zone où on dessine la clé MasterKey, ou null. */
    private Rectangle masterKeyDrawBounds;

    /** Zone où se trouve la clé MasterKey, sur le bureau d'Adrien. */
    private Rectangle masterKeyZone;

    /** Les meubles devant lesquels le joueur peut passer derrière (tables du Foyer). */
    private final List<FrontLayer> frontLayers = new ArrayList<>();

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

    /** @param zone la zone où se tient Bart */
    public void setBartZone(Rectangle zone) {
        this.bartZone = zone;
    }

    /** @param path image dessinée par-dessus le joueur (ex. le bureau PC du hub) */
    public void setForeground(String path) {
        this.foreground = path;
    }

    /** @param zone la zone où se trouve Adrien dans son bureau */
    public void setAdrienZone(Rectangle zone) {
        this.adrienZone = zone;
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
     * Ajoute un meuble que le joueur peut passer derrière.
     *
     * @param image  image transparente du meuble seul (dossier assets)
     * @param depthY le joueur est derrière quand ses pieds sont au-dessus de cette hauteur
     */
    public void addFrontLayer(String image, float depthY) {
        frontLayers.add(new FrontLayer(image, depthY));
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

    /** @return la zone où se tient Bart, ou null si Bart n'est pas dans la salle */
    public Rectangle getBartZone() {
        return bartZone;
    }

    /**
     * @return la zone où se trouve Adrien dans son bureau, ou null si Adrien n'est pas dans la salle
     */
    public Rectangle getAdrienZone() {
        return adrienZone;
    }

    /** @return la zone où on dessine la clé MasterKey, ou null si la salle n'en a pas */
    public Rectangle getMasterKeyDrawBounds() {
        return masterKeyDrawBounds;
    }

    /** @return la zone où se trouve la clé MasterKey, ou null si la salle n'en a pas */
    public Rectangle getMasterKeyZone() {
        return masterKeyZone;
    }

    /** @return l'échelle du joueur dans cette salle (1 = taille normale) */
    public float getPlayerScale() {
        return playerScale;
    }

    public void setPlayerScale(float scale) {
        this.playerScale = scale;
    }
}
