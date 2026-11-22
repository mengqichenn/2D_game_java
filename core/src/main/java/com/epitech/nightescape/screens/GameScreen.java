package com.epitech.nightescape.screens;

import com.epitech.nightescape.game.GameManager;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.items.MasterKey;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.Game;
import com.epitech.nightescape.game.GameStatus;

/**
 * L'écran de jeu : il assemble le modèle, la vue et le contrôleur,
 * gère la caméra et le changement de salle.
 *
 * <pre>
 * GameManager    (modèle)      les règles, sans libGDX
 * RoomLayout     (données)     fond, obstacles, zones, sorties d'une salle
 * HubLayout...     (données)     une classe par salle
 * GameController (contrôleur)  clavier → modèle → dialogue / horloge
 * RoomView       (vue)         dessin de la salle
 * </pre>
 *
 * <p>Chaque image : touches globales, contrôleur, changement de salle éventuel, dessin.</p>
 */
public class GameScreen implements Screen {

    /** Largeur du monde, en pixels. */
    private static final float WORLD_WIDTH = 1920;

    /** Hauteur du monde, en pixels. */
    private static final float WORLD_HEIGHT = 1080;

    /** Arrivée du joueur au début de la partie : devant l'entrée de l'école (open space). */
    private static final float START_X = 1700;

    /** Arrivée du joueur au début de la partie (y). */
    private static final float START_Y = 400;

    /** Le pinceau des images. */
    private SpriteBatch batch;

    /** Le pinceau des formes (contours de debug). */
    private ShapeRenderer shapes;

    /** La caméra 2D. */
    private OrthographicCamera camera;

    /** Garde le format 1920 x 1080 quelle que soit la taille de la fenêtre. */
    private FitViewport viewport;

    /** Le modèle de la partie. */
    private GameManager session;

    /** Le contrôleur (clavier). */
    private GameController controller;

    /** La vue de la salle actuelle. */
    private RoomView roomView;

    /** Le joueur à l'écran. */
    private PlayerView player;

    /** La boîte de dialogue. */
    private DialogueBox dialogue;

    /** L'horloge en haut à gauche. */
    private HudClock hud;

    /** La vue du badge de PON. */
    private PonBadgeView ponBadgeView;

    /** Vrai pendant le retour dans le couloir du 5ème étage après la récupération de la clé. */
    private boolean showTvDoorNoise = false;

    /** Vue de l'easter egg : affiche Hugo à la fin de la quête de Thomas et Kylian. */
    private EasterEggView easterEggView;

    /** Son « hihi » de Michael Jackson, joué en boucle dans le Meetup une fois l'easter egg de Hugo déclenché. */
    private MeetupSound meetupSound;

    /** Le panneau de l'inventaire (touche I). */
    private InventoryView inventoryView;

    /** La vue du journal de quêtes (touche J). */
    private QuestLogView questLogView;

    /** Le jeu de terminal de Tara dans le hub. */
    private TaraTerminalView terminalView;

    /** La fenêtre du mini-jeu du bug (PC du Meetup). */
    private CodeBugView codeBugView;

    /** La fenêtre de la défense finale (grand écran du sous-sol). */
    private FinalDefenseView finalDefenseView;

    /** La vue de l'ordinateur dans la salle TV. */
    private TvRoomComputerView tvRoomComputerView;

    /** La vue de l'ordinateur dans le sous-sol. */
    private BasementDesktopView basementDesktopView;

    /** La carte agrandie de la salle Tolkien. */
    private MapZoomView mapView;

    /** Vrai quand les contours de collision sont affichés (touche F1). */
    private boolean showDebug = false;

    /** Vrai quand la salle a été reconstruite avec Pon hors de sa cellule. */
    private boolean ponShownFree = false;

    /** Nombre de rappels (22h00, 22h30) déjà affichés à l'écran. */
    private int remindersShown = 0;

    /** Vrai quand la salle a été reconstruite avec Hugo présent. */
    private boolean hugoShownPresent = false;

    /** Le jeu, pour changer d'écran à la fin de la partie. */
    private final Game game;

    /**
     * @param game le jeu, utilisé pour afficher l'écran de fin
     */
    public GameScreen(Game game) {
        this.game = game;
    }

    /** Prépare la partie : modèle, salle de départ, joueur, contrôleur et vue. */
    @Override
    public void show() {
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);

        session = new GameManager();
        RoomLayout room = buildRoom(session.getCurrentRoom());
        player = new PlayerView(room.getCollisions());
        player.placeIn(room.getCollisions(), START_X, START_Y);
        dialogue = new DialogueBox();
        hud = new HudClock();
        inventoryView = new InventoryView(session);
        questLogView = new QuestLogView(session.getQuestLog());
        ponBadgeView = new PonBadgeView();
        easterEggView = new EasterEggView();
        meetupSound = new MeetupSound();
        terminalView = new TaraTerminalView();
        codeBugView = new CodeBugView();
        finalDefenseView = new FinalDefenseView();
        tvRoomComputerView = new TvRoomComputerView();
        basementDesktopView = new BasementDesktopView();
        mapView = new MapZoomView();
        controller = new GameController(session, room, player, dialogue, hud, inventoryView, questLogView,ponBadgeView, easterEggView, terminalView, codeBugView, tvRoomComputerView, basementDesktopView, mapView, finalDefenseView);
        Gdx.input.setInputProcessor(controller);    // ajoute les événements clavier au GameController controller
        roomView = new RoomView(session, room, player);
    }

    /**
     * Appelée à chaque image par libGDX.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void render(float delta) {
        handleGlobalKeys();
        session.update(delta);          // le modèle vérifie si la partie est finie
        showNewReminders();
        hud.update(delta);
        // l'écran de fin s'ouvre seulement quand les répliques de fin sont lues
        if (session.getStatus() != GameStatus.RUNNING && controller.isEndingDone()) {
            game.setScreen(new EndScreen(game, session.getStatus() == GameStatus.VICTORY));
            return;
        }
        controller.update(delta);
        // Pon vient d'être libéré : on redessine le sous-sol avec Pon hors de la cellule
        if (session.isPonFreed() && !ponShownFree) {
            ponShownFree = true;
            rebuildCurrentRoom();
        }
        // Hugo vient d'arriver au sous-sol : on redessine la salle avec son corps qui bloque le passage
        if (session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT) && !hugoShownPresent) {
            hugoShownPresent = true;
            rebuildCurrentRoom();
        }
        // le hihi démarre avec l'easter egg de Hugo, puis à chaque retour dans le Meetup
        meetupSound.update(session.getCurrentRoom() == RoomId.MEETUP && easterEggView.isVisible(), soundVolume());
        RoomExit exit = controller.takePendingExit();
        if (exit != null) {
            changeRoom(exit);
        }
        draw();
    }

    /** Affiche sous l'horloge les rappels de 22h00 et 22h30 produits par le modèle. */
    private void showNewReminders() {
        java.util.List<String> reminders = session.getReminderNotifier().getNotifications();
        while (remindersShown < reminders.size()) {
            hud.showNotice(reminders.get(remindersShown));
            remindersShown++;
        }
    }

    /**
     * Donne le volume de la musique choisi dans les réglages du modèle.
     *
     * @return le volume (0 si le son est coupé)
     */
    private float soundVolume() {
        if (session.getSettings().isMuted()) {
            return 0f;
        }
        return session.getSettings().getMusicVolume();
    }

    /** Touches qui ne concernent pas le jeu : quitter (Échap) et debug (F1). */
    private void handleGlobalKeys() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            showDebug = !showDebug;
        }
        // RACCOURCI TEMPORAIRE (test) : F3 téléporte dans la salle LAN. À retirer avant le rendu.
        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)) {
            changeRoom(new RoomExit(new Rectangle(0, 0, 0, 0), RoomId.OPENSPACE_MSC, 330, 200));
        }
    }

    /**
     * Fait passer le joueur dans une autre salle.
     *
     * @param exit la sortie choisie par le joueur
     */
    private void changeRoom(RoomExit exit) {
        RoomId previousRoom = session.getCurrentRoom();
        boolean hasMasterKey = session.getPlayer().getInventory().has(MasterKey.MASTER_KEY_ID);

        if (previousRoom == RoomId.TV_ROOM && exit.getTargetRoom() == RoomId.CORRIDOR_5) {
            session.exitTvRoom();
        }

        session.enterRoom(exit.getTargetRoom());

        // affichage de bruit sur la porte de salle TV
        showTvDoorNoise = previousRoom == RoomId.ADRIEN_OFFICE 
            && exit.getTargetRoom() == RoomId.CORRIDOR_5 
            && hasMasterKey;

        RoomLayout room = buildRoom(exit.getTargetRoom());
        player.placeIn(room.getCollisions(), exit.getSpawnX(), exit.getSpawnY());
        controller.setRoom(room);
        roomView.dispose();
        roomView = new RoomView(session, room, player);
        roomView.setTvDoorNoiseVisible(showTvDoorNoise);
        hud.setTime(session.getClock().getTimeLabel());
    }

    /** Reconstruit la salle actuelle sans bouger le joueur (ex. : Pon libéré). */
    private void rebuildCurrentRoom() {
        RoomLayout room = buildRoom(session.getCurrentRoom());
        Rectangle bounds = player.getBounds();
        player.placeIn(room.getCollisions(), bounds.x, bounds.y);
        controller.setRoom(room);
        roomView.dispose();
        roomView = new RoomView(session, room, player);
        roomView.setTvDoorNoiseVisible(showTvDoorNoise);
    }

    /**
     * Construit la salle demandée.
     *
     * @param id le nom de la salle (donné par le modèle)
     * @return la salle avec son image, ses obstacles et ses sorties
     */
    private RoomLayout buildRoom(RoomId id) {
        switch (id) {
            case HUB:
                return HubLayout.create();
            case FOYER:
                return FoyerLayout.create();
            case CORRIDOR_4:
                return Corridor4Layout.create();
            case CORRIDOR_5:
                return Corridor5Layout.create();
            case TV_ROOM:
                return TvLayout.create();
            case TOLKIEN:
                return TolkienLayout.create();
            case MEETUP:
                return MeetupLayout.create(() -> session.isNpcIn(NpcId.TARA, RoomId.MEETUP));
            case OPENSPACE_MSC:
                return OpenspaceMscLayout.create();
            case ADRIEN_OFFICE:
                return AdrienOfficeLayout.create(
                    () -> session.isNpcIn(NpcId.ADRIEN, RoomId.ADRIEN_OFFICE)
                );
            case BASEMENT:
                return BasementLayout.create(session.isPonFreed(), session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
            case OPEN_SPACE:
            default:
                return OpenSpaceLayout.create(() -> session.isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE));
        }
    }

    /** Dessine la salle, la boîte de dialogue, l'horloge, puis les contours si F1. */
    private void draw() {
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        roomView.render(batch);
        mapView.render(batch);
        dialogue.render(batch);
        inventoryView.render(batch);
        questLogView.render(batch);
        ponBadgeView.render(batch);
        // Hugo est sur la télé du Meetup : on ne le dessine que dans cette salle.
        if (session.getCurrentRoom() == RoomId.MEETUP) {
            easterEggView.render(batch);
        }
        terminalView.render(batch);
        codeBugView.render(batch);
        finalDefenseView.render(batch);
        tvRoomComputerView.render(batch);
        basementDesktopView.render(batch);
        hud.render(batch);
        batch.end();
        if (showDebug) {
            shapes.setProjectionMatrix(camera.combined);
            shapes.begin(ShapeRenderer.ShapeType.Line);
            roomView.renderDebug(shapes);
            shapes.end();
        }
    }

    /**
     * Adapte l'affichage à la nouvelle taille de la fenêtre.
     *
     * @param width  nouvelle largeur de la fenêtre
     * @param height nouvelle hauteur de la fenêtre
     */
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    /** Rien à faire quand le jeu est mis en pause. */
    @Override
    public void pause() {
    }

    /** Rien à faire quand le jeu reprend. */
    @Override
    public void resume() {
    }

    /** Coupe le son et arrête de recevoir les touches quand l'écran est caché. */
    @Override
    public void hide() {
        meetupSound.update(false, 0f);

        // Quand l'écran est caché, on ne reçoit plus les événements clavier.
        if (Gdx.input.getInputProcessor() == controller) {
            Gdx.input.setInputProcessor(null);
        }
    }

    /** Libère toutes les ressources de l'écran. */
    @Override
    public void dispose() {

        if (Gdx.input.getInputProcessor() == controller) {
            Gdx.input.setInputProcessor(null);
        }
        
        batch.dispose();
        shapes.dispose();
        roomView.dispose();
        player.dispose();
        dialogue.dispose();
        hud.dispose();
        inventoryView.dispose();
        questLogView.dispose();
        ponBadgeView.dispose();
        easterEggView.dispose();
        meetupSound.dispose();
        terminalView.dispose();
        codeBugView.dispose();
        finalDefenseView.dispose();
        tvRoomComputerView.dispose();
        basementDesktopView.dispose();
        mapView.dispose();
    }
}
