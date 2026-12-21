package com.taller.patrones.application.observer;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;

public class AnalyticsDamageListener implements DamageListener {
    @Override
    public void onDamage(Battle battle, Character attacker, Character defender, Attack attack, int damage) {
        System.out.println("[ANALYTICS] Ataque registrado: " + attack.getName() + " | Daño: " + damage);
    }
}