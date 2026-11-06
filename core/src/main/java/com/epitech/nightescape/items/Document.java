package com.epitech.nightescape.items;

public abstract class Document extends Item{
    protected String content;

    public Document(String id, String name, String description, String content) {
        super(id, name, description);
        this.content = content;
    }

    public String read() {
        return content;
    }
    
}
