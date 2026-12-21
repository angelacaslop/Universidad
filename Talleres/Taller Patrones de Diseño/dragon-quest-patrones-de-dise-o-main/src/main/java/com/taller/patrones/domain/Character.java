package com.taller.patrones.domain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Character {

    private final String name;
    private int currentHp;
    private final int maxHp;
    private final int attack;
    private final int defense;
    private final int speed;

    private final String characterClass;
    private final String equipment;
    private final List<String> buffs;


    public Character(String name, int maxHp, int attack, int defense, int speed) {
        this(builder()
                .name(name)
                .maxHp(maxHp)
                .attack(attack)
                .defense(defense)
                .speed(speed));
    }

    private Character(Builder builder) {
        this.name = builder.name;
        this.maxHp = builder.maxHp;
        this.currentHp = (builder.currentHp != null) ? builder.currentHp : builder.maxHp;
        this.attack = builder.attack;
        this.defense = builder.defense;
        this.speed = builder.speed;
        this.characterClass = builder.characterClass;
        this.equipment = builder.equipment;
        this.buffs = Collections.unmodifiableList(new ArrayList<>(builder.buffs));
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() { return name; }
    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getSpeed() { return speed; }
    public String getCharacterClass() { return characterClass; }
    public String getEquipment() { return equipment; }
    public List<String> getBuffs() { return buffs; }

    public void takeDamage(int damage) {
        this.currentHp = Math.max(0, currentHp - damage);
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.max(0, Math.min(currentHp, maxHp));
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public double getHpPercentage() {
        return maxHp > 0 ? (double) currentHp / maxHp * 100 : 0;
    }

    public static class Builder {
        private String name = "Aventurero";
        private int maxHp = 100;
        private Integer currentHp = null;
        private int attack = 10;
        private int defense = 10;
        private int speed = 10;
        private String characterClass = "Guerrero";
        private String equipment = "Ninguno";
        private final List<String> buffs = new ArrayList<>();

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder maxHp(int maxHp) {
            this.maxHp = maxHp;
            return this;
        }

        public Builder currentHp(int currentHp) {
            this.currentHp = currentHp;
            return this;
        }

        public Builder attack(int attack) {
            this.attack = attack;
            return this;
        }

        public Builder defense(int defense) {
            this.defense = defense;
            return this;
        }

        public Builder speed(int speed) {
            this.speed = speed;
            return this;
        }

        public Builder characterClass(String characterClass) {
            this.characterClass = characterClass;
            return this;
        }

        public Builder equipment(String equipment) {
            this.equipment = equipment;
            return this;
        }

        public Builder addBuff(String buff) {
            this.buffs.add(buff);
            return this;
        }

        public Character build() {
            return new Character(this);
        }
    }
}