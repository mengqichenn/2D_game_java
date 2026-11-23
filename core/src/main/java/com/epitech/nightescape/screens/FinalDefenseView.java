package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

/**
 * Fenêtre de la défense finale : Hugo pose ses questions sur le grand écran du système central.
 *
 * <p>Elle affiche le titre de l'épreuve, la question et la réponse en cours de saisie.
 * Elle ne décide rien : le contrôleur lui donne le texte et récupère la réponse.</p>
 */
public class FinalDefenseView {

    /** Nombre maximum de caractères dans une réponse. */
    private static final int MAX_INPUT = 55;

    /** Position x du texte : à gauche, à l'intérieur de la vitre du grand écran. */
    private static final float TEXT_X = 475f;

    /** Largeur disponible pour le texte, à l'intérieur de la vitre du grand écran. */
    private static final float TEXT_WIDTH = 970f;

    /** L'image du système central (zoom sur le grand écran), qui sert de fond à la fenêtre. */
    private final Texture background;

    /** La police du texte. */
    private final BitmapFont font;

    /** Vrai quand la fenêtre est ouverte. */
    private boolean visible = false;

    /** Le titre de la fenêtre. */
    private String title = "";

    /** Le texte du mini-jeu (énoncé, code, consigne). */
    private String output = "";

    /** La réponse en cours de saisie. */
    private final StringBuilder input = new StringBuilder();

    /** Charge le fond et la police. */
    public FinalDefenseView() {
        background = new Texture(Gdx.files.internal("ui/final_defense_background.png"));
        font = new BitmapFont(Gdx.files.internal("fonts/terminal.fnt"));
        font.setColor(Color.WHITE);
    }

    /**
     * Ouvre la fenêtre.
     *
     * @param windowTitle le titre affiché en haut
     * @param prompt      le texte du mini-jeu
     */
    public void open(String windowTitle, String prompt) {
        title = windowTitle;
        output = prompt;
        input.setLength(0);
        visible = true;
    }

    /** Ferme la fenêtre. */
    public void close() {
        visible = false;
    }

    /** @return vrai si la fenêtre est ouverte */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Remplace le texte affiché (le modèle donne le nouvel énoncé).
     *
     * @param prompt le nouveau texte
     */
    public void setOutput(String prompt) {
        output = prompt;
    }

    /**
     * Ajoute un caractère à la réponse.
     *
     * @param character la touche tapée
     */
    public void type(char character) {
        if (character >= 32 && character != 127 && input.length() < MAX_INPUT) {
            input.append(character);
        }
    }

    /** Efface le dernier caractère de la réponse. */
    public void backspace() {
        if (input.length() > 0) {
            input.deleteCharAt(input.length() - 1);
        }
    }

    /**
     * Récupère la réponse tapée et vide la saisie.
     *
     * @return la réponse du joueur
     */
    public String takeAnswer() {
        String answer = input.toString();
        input.setLength(0);
        return answer;
    }

    /**
     * Dessine la fenêtre si elle est ouverte.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }
        batch.draw(background, 0, 0, 1920, 1080);
        font.setColor(Color.YELLOW);
        font.draw(batch, title, TEXT_X, 830, TEXT_WIDTH, Align.left, false);
        font.setColor(Color.WHITE);
        font.getData().setScale(0.72f);   // les 15 lignes doivent tenir dans le verre
        font.draw(batch, output, TEXT_X, 790, TEXT_WIDTH, Align.left, true);
        font.getData().setScale(1f);      // taille normale pour la suite
        font.draw(batch, "> " + input + "_", TEXT_X, 390);
        font.setColor(Color.YELLOW);
        font.draw(batch, "Entrée : envoyer | Échap : fermer", TEXT_X, 345);
    }

    /** Libère l'image de fond et la police. */
    public void dispose() {
        background.dispose();
        font.dispose();
    }
}