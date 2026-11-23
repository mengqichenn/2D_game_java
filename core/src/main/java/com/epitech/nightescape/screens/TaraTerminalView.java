package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

/**
 * La vue du terminal de Tara, au hub.
 * Elle dessine le texte tapé et la réponse du mini-jeu (commandes ls, cat, grep).
 */
public class TaraTerminalView {

    // Image de fond du terminal
    private final Texture background;
    // Police pour le texte du terminal
    private final BitmapFont font;
    private final BitmapFont commandFont;
    

    // Indique si le terminal est ouvert ou non
    private boolean visible = false;
    // Texte affiché dans le terminal (les noms des fichiers etc.), vide au départ
    private String output = "";
    // Conserve l'input de joueur, vide au départ
    private final StringBuilder input = new StringBuilder();

    /**
     * Constructeur de la vue du terminal de Tara.
     */
    public TaraTerminalView() {
        background = new Texture(Gdx.files.internal("ui/terminal_background.png"));

        // Créez une instance de BitmapFont pour le texte
        font = new BitmapFont();
        font.getData().setScale(1.5f); // Ajustez la taille du texte
        font.setColor(Color.WHITE);
        commandFont = new BitmapFont(Gdx.files.internal("fonts/terminal.fnt"));
        commandFont.setColor(Color.WHITE);
    }
 
 
    /**
     * Ouvrir le terminal avec un prompt.
     * @param prompt
     */
    public void open(String prompt) {
        output = prompt;    // Enregistre le prompt dans l'output
        input.setLength(0); // Réinitialise l'input
        visible = true;
    }


    /**
     * Fermer le terminal.
     */
    public void close() {
        visible = false;
    }

    /**
     * Vérifie si le terminal est visible.
     * @return
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Actualise le texte affiché dans le terminal avec un nouveau prompt.
     * @param prompt
     */
    public void setOutput(String prompt) {
        output = prompt;
    }

    /**
     * Ajoute un caractère à l'input du joueur.
     * @param character
     */
    public void type(char character) {
        if (character >= 32 && character != 127 && input.length() < 55) {
            input.append(character);
        }
    }

    /**
     * Supprime le dernier caractère de l'input du joueur.
     */
    public void backspace() {
        if (input.length() >0) {
            input.deleteCharAt(input.length() -1);
        }
    }

    /**
     * Récupère la commande saisie par le joueur et réinitialise l'input.
     * @return
     */
    public String takeCommand() {
        String command = input.toString();
        input.setLength(0);
        return command;
    }


    /**
     * Dessine le terminal à l'écran.
     * @param batch
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }

        batch.draw(background, 0, 0, 1920, 1080); // Dessine l'image de fond du terminal

        font.setColor(Color.WHITE);
        // Commande saisie après l'invite (~/logistics$) dans l'image.
        commandFont.draw(batch, input + "_", 1045, 850);
        // Affiche le texte de sortie (prompt) dans l'image.
        commandFont.draw(batch, output,470, 800, 860, Align.left, true);

        font.setColor(Color.YELLOW);
        font.draw(batch, "Entrée : envoyer | Échap : fermer", 470, 490);
    }

    /**
     * Libère les images et polices du terminal.
     */
    public void dispose() {
        background.dispose();
        commandFont.dispose();
        font.dispose();
    }


    
}
