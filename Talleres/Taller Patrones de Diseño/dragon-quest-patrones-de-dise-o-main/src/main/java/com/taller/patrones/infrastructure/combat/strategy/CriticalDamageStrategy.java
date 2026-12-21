package com.taller.patrones.infrastructure.combat.strategy;
import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Character;

public class CriticalDamageStrategy implements DamageStrategy {
    @Override
    public int calculate(Character attacker, Character defender, Attack attack) {
        int raw = attacker.getAttack() * attack.getBasePower() / 100;
        int baseDamage = Math.max(1, raw - defender.getDefense());
        boolean isCritical = Math.random() < 0.20; // 20% de probabilidad
        return isCritical ? (int) (baseDamage * 1.5) : baseDamage;
    }
}