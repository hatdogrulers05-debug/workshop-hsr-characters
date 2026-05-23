package org.example;

public class Character {
    private int id;
    private String name;
    private String path;
    private int level;

    public Character(int id, String name, String path, int level) {
        this.id = id;
        this.name = name;
        this.path = path;
        this.level = level;
    }

    // Getters for JavaFX TableView data mapping
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPath() { return path; }
    public int getLevel() { return level; }
}