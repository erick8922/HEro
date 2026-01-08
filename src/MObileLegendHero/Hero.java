package MObileLegendHero;

import java.io.Serializable;

public class Hero implements Serializable {
    
    private int id;
    private String name;
    private String role;
    private int level;
    private double winRate;
    private String specialty;
    
    public Hero (int id, String name, String role, int level, double winRate, String specialty) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.level = level;
        this.winRate = winRate;
        this.specialty = specialty;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
    
}
