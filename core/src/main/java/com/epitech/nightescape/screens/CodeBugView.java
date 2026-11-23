package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

/**
 * Fenêtre du mini-jeu du bug de Thomas et Kylian (au PC du Meetup).
 *
 * <p>Elle affiche un titre, le code à corriger et la réponse en cours de saisie.
 * Elle ne décide rien : le contrôleur lui donne le texte et récupère la réponse.</p>
 */
public class CodeBugView {

    /** Nombre maximum de caractères dans une réponse. */
    private static final int MAX_INPUT = 55;

    /** Position x du texte : à gauche, à l'intérieur de l'écran du PC. */
    private static final float TEXT_X = 505f;

    /** Largeur disponible pour le texte, à l'intérieur de l'écran du PC. */
    private static final float TEXT_WIDTH = 905f;

    /** L'image du poste de la régie (zoom sur le PC), qui sert de fond à la fenêtre. */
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
    public CodeBugView() {
        background = new Texture(Gdx.files.internal("ui/meetup_pc_background.png"));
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
        font.draw(batch, title, TEXT_X, 840, TEXT_WIDTH, Align.left, false);
        font.setColor(Color.WHITE);
        font.draw(batch, output, TEXT_X, 800, TEXT_WIDTH, Align.left, true);
        font.draw(batch, "> " + input + "_", TEXT_X, 470);
        font.setColor(Color.YELLOW);
        font.draw(batch, "Entrée : envoyer | Échap : fermer", TEXT_X, 405);
    }

    /** Libère l'image de fond et la police. */
    public void dispose() {
        background.dispose();
        font.dispose();
    }
}