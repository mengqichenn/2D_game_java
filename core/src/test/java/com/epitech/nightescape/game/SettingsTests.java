package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
 
// Tests de Settings
class SettingsTest {
 
// Marge d'erreur pour comparer des nombres à virgule
    private static final float DELTA = 0.0001f;
 
// Au départ : volumes à moitié, son actif, fenêtre
@Test
void startsWithDefaultSettings() {
    Settings settings = new Settings();
    assertEquals(0.5f, settings.getMusicVolume(), DELTA);
    assertEquals(0.5f, settings.getEffectsVolume(), DELTA);
    assertFalse(settings.isMuted());
    assertFalse(settings.isFullscreen());
}

// Teste le réglage du volume de la musique

@Test
void setMusicVolumeIsKept() {
    Settings settings = new Settings();
    settings.setMusicVolume(0.8f);
    assertEquals(0.8f, settings.getMusicVolume(), DELTA);
}

@Test
void setMusicVolumeAboveOneBecomesOne() {
    Settings settings = new Settings();
    settings.setMusicVolume(3.0f);
    assertEquals(1.0f, settings.getMusicVolume(), DELTA);
}

@Test
void setMusicVolumeBelowZeroBecomesZero() {
    Settings settings = new Settings();
    settings.setMusicVolume(-2.0f);
    assertEquals(0.0f, settings.getMusicVolume(), DELTA);
}

@Test
void musicVolumeAcceptsTheLimits() {
        Settings settings = new Settings();
        settings.setMusicVolume(0f);
        assertEquals(0f, settings.getMusicVolume(), DELTA);
        settings.setMusicVolume(1f);
        assertEquals(1f, settings.getMusicVolume(), DELTA);
    }
 
    
@Test
void musicVolumeIgnoresNaN() {
        Settings settings = new Settings();
        settings.setMusicVolume(0.2f);
        settings.setMusicVolume(Float.NaN);
        assertEquals(0.2f, settings.getMusicVolume(), DELTA);
    }

// Teste le réglage du volume des effets sonores
@Test
void setEffectsVolumeIsKept() {
    Settings settings = new Settings();
    settings.setEffectsVolume(0.8f);
    assertEquals(0.8f, settings.getEffectsVolume(), DELTA);

    settings.setEffectsVolume(3.0f);
    assertEquals(1.0f, settings.getEffectsVolume(), DELTA);

    settings.setEffectsVolume(-1.0f);
    assertEquals(0.0f, settings.getEffectsVolume(), DELTA);

}

// Changer la musique ne change pas les effets, et l'inverse
@Test
void musicAndEffectsAreIndependent(){
    Settings settings = new Settings();
    settings.setMusicVolume(0.8f);
    settings.setEffectsVolume(0.3f);
    assertEquals(0.8f, settings.getMusicVolume(), DELTA);
    assertEquals(0.3f, settings.getEffectsVolume(), DELTA);
}

//teste le réglage du son coupé
@Test
void toggleMuteSwitchesTheSound() {
    Settings settings = new Settings();

    settings.toggleMute();
    assertTrue(settings.isMuted());

    settings.toggleMute();
    assertFalse(settings.isMuted());
}

//teste le réglage du plein écran
@Test
void toggleFullscreenSwitchesTheMode() {
    Settings settings = new Settings();

    settings.toggleFullscreen();
    assertTrue(settings.isFullscreen());

    settings.toggleFullscreen();
    assertFalse(settings.isFullscreen());
}

// teste que les réglages sont indépendants
@Test
void muteAndFullscreenAreIndependent() {
    Settings settings = new Settings();

    settings.toggleMute();
    assertFalse(settings.isFullscreen());

    settings.toggleFullscreen();
    assertTrue(settings.isMuted());
   

}
}