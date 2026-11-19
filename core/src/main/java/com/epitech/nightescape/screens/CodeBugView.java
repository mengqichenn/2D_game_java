package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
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

    /** Le fond sombre de la fenêtre (une image de 1 pixel étirée). */
    private final Texture panel;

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
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(new Color(0.03f, 0.05f, 0.1f, 0.95f));
        pixmap.fill();
        panel = new Texture(pixmap);
        pixmap.dispose();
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
        batch.draw(panel, 300, 200, 1320, 680);
        font.setColor(Color.YELLOW);
        font.draw(batch, title, 340, 850, 1240, Align.left, false);
        font.setColor(Color.WHITE);
        font.draw(batch, output, 340, 790, 1240, Align.left, true);
        font.draw(batch, "> " + input + "_", 340, 320);
        font.setColor(Color.YELLOW);
        font.draw(batch, "Entrée : envoyer | F2 : fermer", 340, 250);
    }

    /** Libère le fond et la police. */
    public void dispose() {
        panel.dispose();
        font.dispose();
    }
}