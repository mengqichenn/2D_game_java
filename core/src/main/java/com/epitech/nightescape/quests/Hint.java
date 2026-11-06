package com.epitech.nightescape.quests;

public class Hint {
    private HintLevel level;
    private String text;

    public Hint(HintLevel level, String text) {
        this.level = level;
        this.text = text;
    }

    public HintLevel getLevel() {
        return level;
    }

    public String getText() {
        return text;
    }
    
}
