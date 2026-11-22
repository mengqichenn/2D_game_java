package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.GameManager;
import com.epitech.nightescape.items.MasterKey;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * La VUE d'une salle : elle dessine le fond, les objets, les PNJ, le joueur
 * et l'image de premier plan, dans le bon ordre (profondeur).
 * Elle LIT le modèle, elle ne le modifie jamais.
 *
 * <p>Elle ne dessine que ce que la salle contient : seulement les PNJ de la salle,
 * pas de bonbon si sa zone vaut null, pas d'image de premier plan si la salle n'en a pas.</p>
 */
public class RoomView {

    /** Le modèle (pour savoir si le bonbon est ramassé). */
    private final GameManager session;

    /** La salle à dessiner. */
    private final RoomLayout room;

    /** Le joueur à dessiner. */
    private final PlayerView player;

    /** L'image de fond. */
    private final MapRenderer background;

    /** Les images des PNJ (même ordre que les NpcSpot de la salle). */
    private final List<Texture> npcTextures = new ArrayList<>();

    /** Le sprite du bonbon. */
    private final Texture candySprite;

    /** Le sprite gu gâteau. */
    private final Texture cakeSprite; 

    /** Le sprite de la MasterKey. */
    private final Texture masterKeySprite;

    /** le bruit depuis la salle TV. */
    private boolean tvDoorNoiseVisible;
    private final Texture tvDoorNoise;

    /** L'indicateur lumineux de l'ascenseur vers le sous-sol, dans le couloir 4. */
    private final Texture basementElevatorHint;

    /** La police de caractères pour les alertes sur la TV. */
    private final BitmapFont tvAlertFont;
    private final GlyphLayout tvAlertLayout = new GlyphLayout();

    /** L'image de premier plan (bureau PC du hub), ou null si la salle n'en a pas. */
    private final Texture pcOverlay;

    /** Les images des meubles à redessiner par-dessus le joueur (même ordre que les FrontLayer de la salle). */
    private final List<Texture> frontTextures = new ArrayList<>();

    /**
     * @param session le modèle (pour savoir si le bonbon est ramassé)
     * @param room    la salle à dessiner
     * @param player  le joueur à dessiner
     */
    public RoomView(GameManager session, RoomLayout room, PlayerView player) {
        this.session = session;
        this.room = room;
        this.player = player;
        background = new MapRenderer(room.getBackground());
        for (NpcSpot npc : room.getNpcs()) {
            npcTextures.add(new Texture(Gdx.files.internal(npc.getSprite())));
        }
        candySprite = new Texture(Gdx.files.internal("items/candy.png"));
        masterKeySprite = new Texture(Gdx.files.internal("items/master_key.png"));
        cakeSprite = new Texture(Gdx.files.internal("items/cake.png"));
        if (room.getForeground() != null) {
            pcOverlay = new Texture(Gdx.files.internal(room.getForeground()));
        } else {
            pcOverlay = null;
        }
        for (FrontLayer layer : room.getFrontLayers()) {
            frontTextures.add(new Texture(Gdx.files.internal(layer.getImage())));
        }

        // Alerte de "AIDEZ-MOI" dans la salle TV
        if ("rooms/tv_room.png".equals(room.getBackground())) {
            tvAlertFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
            tvAlertFont.setColor(Color.RED);
            tvAlertFont.getData().setScale(0.8f);
        } else {
            tvAlertFont = null;
        }

        // Bruit depuis la salle TV
        if ("rooms/corridor_5.png".equals(room.getBackground())) {
            tvDoorNoise = new Texture(Gdx.files.internal("rooms/tv_door_noise.png"));
        } else {
            tvDoorNoise = null;
        }

        // Indicateur vert au-dessus de l'ascenseur gauche du couloir 4.
        if ("rooms/corridor_4.png".equals(room.getBackground())) {
            basementElevatorHint = new Texture(Gdx.files.internal("rooms/corridor_4_elevator.png"));
        } else {
            basementElevatorHint = null;
        }
    }

    /**
     * @param visible vrai si le bruit depuis la salle TV doit être affiché
     */
    public void setTvDoorNoiseVisible(boolean visible) {
        this.tvDoorNoiseVisible = visible;
    }

    /**
     * Dessine la salle (à appeler entre batch.begin() et batch.end()).
     *
     * @param batch le pinceau libGDX
     */
    public void render(SpriteBatch batch) {
        background.render(batch);

        // L'ascenseur devient visible dès que l'accès au sous-sol est possible.
        if (basementElevatorHint != null && session.canEnterBasement()) {
            batch.draw(basementElevatorHint, 0, 0, 1920, 1080);
        }

        // l'alerte "AIDEZ-MOI" dessinée sur l'écran de la TV
        if (tvAlertFont != null) {
            String message = "AIDEZ-MOI !";
            tvAlertLayout.setText(tvAlertFont, message);

            float x = 755f - tvAlertLayout.width / 2f;
            tvAlertFont.draw(batch, message, x, 790f);
        }

        drawCandy(batch);
        drawMasterKey(batch);
        drawNpcsAndPlayer(batch);
        drawDeskOverlay(batch);
        drawFrontLayers(batch);
        drawCake(batch);

        // bruit depuis la salle TV
        if (tvDoorNoiseVisible && tvDoorNoise != null) {
            batch.draw(tvDoorNoise, 1590f, 720f, 340f, 194f);
        }
    }

    /**
     * Dessine les obstacles en lignes (touche F1).
     *
     * @param shapes le pinceau de formes
     */
    public void renderDebug(ShapeRenderer shapes) {
        room.getCollisions().drawDebug(shapes);

        Rectangle computerZone = room.getComputerZone();
        if (computerZone != null) {
            shapes.setColor(Color.CYAN);
            shapes.rect(computerZone.x, computerZone.y, computerZone.width, computerZone.height);
        }

        for (NpcSpot npc : room.getNpcs()) {
            // La zone où le joueur peut déclencher la conversation avec le PNJ
            Rectangle zone = npc.getZone();
            shapes.setColor(Color.YELLOW);
            shapes.rect(zone.x, zone.y, zone.width, zone.height);

            // L'aire de dessin du sprite PNJ (si elle est définie)
            Rectangle drawBounds = npc.getDrawBounds();
            if (drawBounds != null) {
                shapes.setColor(Color.VIOLET);
                shapes.rect(drawBounds.x, drawBounds.y, drawBounds.width, drawBounds.height);
            }

        }
    }

    /**
     * Dessine le bonbon s'il y en a un dans la salle et qu'il n'est pas ramassé.
     *
     * @param batch le pinceau libGDX
     */
    private void drawCandy(SpriteBatch batch) {
        if (room.getItemZone() != null && !session.isCandyPickedUp()) {
            batch.draw(candySprite, 1075, 538, 50, 23);
        }
    }

    /** 
     * Dessine le gâteau s'il y en a un dans la salle et qu'il n'est pas ramassé.
     * 
     * @param batch le pinceau libGDX
     */
    private void drawCake(SpriteBatch batch) {
        Rectangle bounds = room.getCakeDrawBounds();
        if (bounds != null && session.isCakeAvailable()) {
            batch.draw(cakeSprite, bounds.x, bounds.y, bounds.width, bounds.height);
        }
    }
        

    /**
     * Dessine la MasterKey s'il y en a une dans la salle et qu'elle n'est pas ramassée.
     * @param batch
     */
    private void drawMasterKey(SpriteBatch batch) {
        Rectangle zone = room.getMasterKeyDrawBounds();

        boolean hasKey = session.getPlayer().getInventory().has(MasterKey.MASTER_KEY_ID);

        if (zone != null && !hasKey) {
            float width = 130; 
            float height = width * masterKeySprite.getHeight() / masterKeySprite.getWidth();

            batch.draw(masterKeySprite, zone.x + (zone.width - width) / 2f, zone.y + (zone.height - height) / 2f, width, height);
        }
    }


    /**
     * Dessine les PNJ et le joueur dans le bon ordre : d'abord les PNJ
     * devant lesquels le joueur passe, puis le joueur, puis les PNJ
     * derrière lesquels il est (ses pieds sont plus hauts que les leurs).
     *
     * @param batch le pinceau libGDX
     */
    private void drawNpcsAndPlayer(SpriteBatch batch) {
        List<NpcSpot> npcs = room.getNpcs();
        float playerY = player.getBounds().y;
        for (int i = 0; i < npcs.size(); i++) {
            if (isHere(npcs.get(i)) && playerY <= npcs.get(i).getZone().y + RoomLayout.NPC_DEPTH_OFFSET) {
                drawNpc(batch, npcTextures.get(i), npcs.get(i));
            }
        }
        player.render(batch, room.getPlayerScale());
        for (int i = 0; i < npcs.size(); i++) {
            if (isHere(npcs.get(i)) && playerY > npcs.get(i).getZone().y + RoomLayout.NPC_DEPTH_OFFSET) {
                drawNpc(batch, npcTextures.get(i), npcs.get(i));
            }
        }
    }

    /**
     * @param npc un PNJ de la salle
     * @return vrai si le PNJ est dans la salle en ce moment (Tara se déplace)
     */
    private boolean isHere(NpcSpot npc) {
        return session.isNpcIn(npc.getNpc(), session.getCurrentRoom());
        
    }

    /**
     * Dessine un PNJ debout dans sa zone : 300 pixels de haut, largeur
     * proportionnelle à son image, centré dans la zone.
     *
     * @param batch   le pinceau libGDX
     * @param texture l'image du PNJ
     * @param npc     le PNJ à dessiner
     */
    private void drawNpc(SpriteBatch batch, Texture texture, NpcSpot npc) {
        Rectangle drawBounds = npc.getDrawBounds();

        // Aucun drawBounds défini, on dessine le PNJ dans sa zone
        if (drawBounds == null) {
            Rectangle zone = npc.getZone();
            float height = 300;
            float width = texture.getWidth() * height / texture.getHeight();
            float x = zone.x + (zone.width - width) / 2;
            batch.draw(texture, x, zone.y + 30, width, height);
            return;
        } 

        // Un drawBounds est défini, on dessine le PNJ dans cette zone
        float ratio = (float) texture.getWidth() / texture.getHeight();
        float width = drawBounds.width;
        float height = width / ratio;

        if (height > drawBounds.height) {
            height = drawBounds.height;
            width = height * ratio;
        }

        float x = drawBounds.x + (drawBounds.width - width) / 2;
        float y = drawBounds.y + (drawBounds.height - height) / 2;
        batch.draw(texture, x, y, width, height);

    }

    /**
     * Dessine l'image de premier plan par-dessus le joueur quand il passe
     * derrière le meuble (le dessus du bureau cache ses pieds).
     *
     * @param batch le pinceau libGDX
     */
    private void drawDeskOverlay(SpriteBatch batch) {
        if (pcOverlay != null && player.getBounds().y > RoomLayout.PC_DESK_BACK_Y) {
            batch.draw(pcOverlay, 0, 0, 1920, 1080);
        }
    }

    /**
     * Redessine chaque meuble par-dessus le joueur quand il est derrière lui
     * (ses pieds sont plus hauts que la hauteur du meuble).
     *
     * @param batch le pinceau libGDX
     */
    private void drawFrontLayers(SpriteBatch batch) {
        List<FrontLayer> layers = room.getFrontLayers();
        for (int i = 0; i < layers.size(); i++) {
            if (player.getBounds().y > layers.get(i).getDepthY()) {
                batch.draw(frontTextures.get(i), 0, 0, 1920, 1080);
            }
        }
    }

    /** Libère les images. */
    public void dispose() {
        background.dispose();

        if (tvAlertFont != null) {
            tvAlertFont.dispose();
        }

        if (tvDoorNoise != null) {
            tvDoorNoise.dispose();
        }
        if (basementElevatorHint != null) {
            basementElevatorHint.dispose();
        }

        for (Texture texture : npcTextures) {
            texture.dispose();
        }
        candySprite.dispose();
        if (pcOverlay != null) {
            pcOverlay.dispose();
        }
        for (Texture texture : frontTextures) {
            texture.dispose();
        }
        cakeSprite.dispose();
        masterKeySprite.dispose();

    }
}
