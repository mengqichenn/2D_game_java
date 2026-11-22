package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.audio.Music;

/**
 * La vue de l'ordinateur de Hugo au sous-sol.
 * Elle affiche le bureau, les documents de Pon à lire (quête 8) et joue le message vocal.
 * Elle dessine seulement : le modèle décide.
 */
public class BasementDesktopView {
    private final Texture desktopBackground;   // fond d'écran du bureau de l'ordinateur
    private final Texture documentBackground; // fenêtre pour afficher le contenu des fichiers
    private final BitmapFont titleFont;      // police pour le texte dans la fenêtre pour afficher le titre des fichiers
    private final BitmapFont contentFont;    // police pour le texte dans la fenêtre pour afficher le contenu des fichiers

    /** Largeur de la zone de texte dans la fenêtre du document. */
    private static final float TEXT_WIDTH = 1230f;
    /** Hauteur maximale de la zone de texte dans la fenêtre du document. */
    private static final float TEXT_MAX_HEIGHT = 500f;
    /** Taille normale du texte du document. */
    private static final float TEXT_SCALE = 0.45f;
    /** Taille minimale du texte : en dessous, il serait illisible. */
    private static final float TEXT_MIN_SCALE = 0.25f;

    private boolean visible = false;
    private boolean reading = false;
    private String title = "";    // titre du document affiché
    private String content = "";  // contenu du document affiché

    private Music voiceMessage;

    /**
     * Prépare la vue de l'ordinateur de Hugo (images, police et son).
     */
    public BasementDesktopView() {
        desktopBackground = new Texture(Gdx.files.internal("ui/basement_pc_desktop.png"));
        documentBackground = new Texture(Gdx.files.internal("ui/basement_pc_desktop_files.png"));
        titleFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        contentFont = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));

        titleFont.getData().setScale(0.6f);
        titleFont.setColor(Color.WHITE);
        contentFont.getData().setScale(0.45f);
        contentFont.setColor(Color.WHITE);
    }

    /**
     * Ouvre le bureau de l'ordinateur qui se trouve dans le sous-sol.
     */
    public void open() {
        visible = true;
        reading = false;
        content = "";  // réinitialise le contenu du document affiché
    }

    /**
     * Ouvre la fenêtre pour afficher le contenu d'un document.
     * @param title
     * @param content
     */
    public void showDocument(String title, String content){
        this.title = title;
        this.content = content;
        fitContentToWindow();
        reading = true;
    }

    /**
     * Réduit la taille du texte jusqu'à ce que le document tienne dans la fenêtre.
     */
    private void fitContentToWindow() {
        float scale = TEXT_SCALE;
        GlyphLayout layout = new GlyphLayout();
        do {
            contentFont.getData().setScale(scale);
            layout.setText(contentFont, content, Color.WHITE, TEXT_WIDTH, Align.left, true);
            scale -= 0.02f;
        } while (layout.height > TEXT_MAX_HEIGHT && scale >= TEXT_MIN_SCALE);
    }

    /**
     * Ferme le bureau de l'ordinateur.
     */
    public void close(){
        visible = false;
        stopVoiceMessage();
    }

    /**
     * @return vrai si le bureau de l'ordinateur est affiché
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * @return vrai si la fenêtre pour afficher le contenu d'un document est ouverte
     */
    public boolean isReading() {
        return reading;
    }

    /**
     * Dessine le bureau de l'ordinateur et la fenêtre pour afficher le contenu des fichiers.
     * @param batch
     */
    public void render(SpriteBatch batch) {
        if (!isVisible()) {
            return;
        }

        Texture background = reading
                ? documentBackground
                : desktopBackground;

        batch.draw(background, 0,0,1920, 1080); // Dessine l'image de l'écran de l'ordinateur selon l'état (lecture ou pas lecture des document)

        if (reading) {
            // Dessine le texte du document affiché
            titleFont.draw(batch, title, 350, 760, 1230, Align.center, true);
            contentFont.draw(batch, content, 350, 690, 1230, Align.left, true);
        }
    }

    /**
     * Joue le message vocal de Pon.
     *
     * @param audioPath le chemin du fichier audio
     */
    public void playVoiceMessage(String audioPath) {
        stopVoiceMessage(); // Arrête la lecture précédente si elle est en cours

        voiceMessage = Gdx.audio.newMusic(Gdx.files.internal(audioPath));
        voiceMessage.setLooping(false);
        voiceMessage.play();
    }

    /**
     * Arrête le message vocal de Pon.
     */
    public void stopVoiceMessage() {
        if (voiceMessage != null) {
            voiceMessage.stop();
            voiceMessage.dispose();
            voiceMessage = null;
        }
    }

    /**
     * Libère les ressources de la vue.
     */
    public void dispose() {
        desktopBackground.dispose();
        documentBackground.dispose();
        titleFont.dispose();
        contentFont.dispose();
        stopVoiceMessage();
    }
}
