package com.taller.patrones.domain;
import java.util.List;


public class Attack {
    private final String name;
    private final int basePower;
    private final AttackType type;

    public Attack(String name, int basePower, AttackType type) {
        this.name = name;
        this.basePower = basePower;
        this.type = type;
    }

    public String getName() { return name; }
    public int getBasePower() { return basePower; }
    public AttackType getType() { return type; }

    public List<Attack> flatten() {
        return List.of(this);
    }

    public enum AttackType {
        NORMAL, SPECIAL, STATUS, CRITICAL
    }

}