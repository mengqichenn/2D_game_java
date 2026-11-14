package com.epitech.nightescape.screens;

/**
 * Une image dessinée PAR-DESSUS le joueur quand il passe derrière un meuble
 * (par exemple une table du Foyer : on ne doit voir que le haut de son corps).
 *
 * <p>Donnée pure, sans libGDX : le chemin de l'image et la hauteur à partir de
 * laquelle le joueur est considéré « derrière » le meuble.</p>
 */
public final class FrontLayer {

    /** Chemin de l'image (dossier assets), transparente sauf sur le meuble. */
    private final String image;

    /** Hauteur (y des pieds du joueur) au-dessus de laquelle le joueur est derrière le meuble. */
    private final float depthY;

    /**
     * @param image  chemin de l'image de premier plan (dossier assets)
     * @param depthY le joueur est derrière le meuble quand ses pieds sont au-dessus de cette hauteur
     */
    public FrontLayer(String image, float depthY) {
        this.image = image;
        this.depthY = depthY;
    }

    /** @return le chemin de l'image de premier plan */
    public String getImage() {
        return image;
    }

    /** @return la hauteur à partir de laquelle le joueur passe derrière le meuble */
    public float getDepthY() {
        return depthY;
    }
}
