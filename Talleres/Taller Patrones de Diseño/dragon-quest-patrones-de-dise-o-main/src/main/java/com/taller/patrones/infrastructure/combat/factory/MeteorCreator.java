package com.taller.patrones.infrastructure.combat.factory;
import com.taller.patrones.domain.Attack;

public class MeteorCreator implements AttackCreator {
    @Override
    public Attack createAttack() {
        return new Attack("Meteoro", 120, Attack.AttackType.SPECIAL);
    }
}