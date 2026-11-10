package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.ActionCost;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.entities.OrganizerNpc;
import java.util.List;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Candy; 

public class GameScreen implements Screen {
    private SpriteBatch batch;
    private MapRenderer mapRenderer;
    private static final float WORLD_WIDTH = 1920;
    private static final float WORLD_HEIGHT = 1080;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private PlayerView player;
    private DialogueBox dialogue;
    private HudClock hud;
    private CollisionLayer collisions;
    private ShapeRenderer shapes;
    private Rectangle doorZone;
    private Rectangle itemZone;
    private boolean itemPickedUp;
    private GameClock clock;
    private OrganizerNpc bart;
    private Rectangle bartZone;
    private int bartLine = 0;
    private Player hero;
    private Candy candy; 

    @Override
    public void show() {
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        mapRenderer = new MapRenderer("rooms/hub.png");
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        collisions = new CollisionLayer();
        collisions.add(245, 605, 680, 185); // établi des imprimantes 3D
        collisions.add(1080, 415, 505, 225); // table du haut + chaises
        collisions.add(1078, 165, 540, 247); // table du bas + chaises
        collisions.add(145, 0, 930, 320); // grand bureau à gauche
        collisions.add(0, 650, 1920, 430); // mur du fond (casiers, TV, plante)
        collisions.add(0, 0, 60, 650); // mur de gauche
        collisions.add(1745, 0, 175, 650); // mur de droite
        collisions.add(1585, 560, 160, 100); // coin en biais en haut à droite
        doorZone = new Rectangle(40, 300, 140, 300); // zone devant la porte de gauche
        itemZone = new Rectangle(1060, 530, 80, 40);
        bart = new OrganizerNpc();
        bartZone = new Rectangle(750, 450, 40, 40);
        player = new PlayerView(collisions);
        hero = new Player();
        dialogue = new DialogueBox();
        clock = new GameClock();
        hud = new HudClock();
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            dialogue.hide();
        }
        player.update(delta);
        if (player.getBounds().overlaps(doorZone) && Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            dialogue.show("Porte", "Elle est vérrouillée.");
        }
        if (!itemPickedUp && player.getBounds().overlaps(itemZone) && Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            itemPickedUp = true;
            candy = new Candy();
            hero.getInventory().add(candy); 
            clock.spend(ActionCost.USE_ITEM);
            hud.setTime(clock.getTimeLabel());
            dialogue.show("Objet", "Tu as ramassé un bonbon.");
        }
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        mapRenderer.render(batch);
        player.render(batch);
        dialogue.render(batch);
        hud.render(batch);
        batch.end();
        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Line);
        collisions.drawDebug(shapes);
        shapes.end();
        if (!itemPickedUp) {
            shapes.setColor(Color.YELLOW);
            shapes.begin(ShapeRenderer.ShapeType.Filled);
            shapes.rect(itemZone.x + 30, itemZone.y, 40, 40);
            shapes.end();
            shapes.setColor(Color.WHITE);
        }

        if (player.getBounds().overlaps(bartZone) && Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            if (bartLine == 0) {
                if (hero.getInventory().has("candy")) {
                    bart.trade(candy, hero);
                    hero.getInventory().remove(candy);
                } else {
                    bart.interact(null);
                }
                clock.spend(ActionCost.TALK);
                hud.setTime(clock.getTimeLabel());
            }
            List<String> lines = bart.getLastLines();
            if (bartLine < lines.size()) {
                dialogue.show("Bart", lines.get(bartLine));
                bartLine++;
            } else {
                dialogue.hide();
                bartLine = 0;
            }
        }
        
        shapes.setColor(Color.BLUE);
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.rect(bartZone.x, bartZone.y, bartZone.width, bartZone.height);
        shapes.end();
        shapes.setColor(Color.WHITE);

    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        batch.dispose();
        mapRenderer.dispose();
        player.dispose();
        dialogue.dispose();
        hud.dispose();

    }

}