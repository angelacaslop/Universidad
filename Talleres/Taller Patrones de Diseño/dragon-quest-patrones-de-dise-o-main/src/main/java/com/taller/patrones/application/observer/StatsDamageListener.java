// Apartado 6, observer
package com.taller.patrones.application.observer;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;

public class StatsDamageListener implements DamageListener {
    private int totalDamageDealt = 0;

    @Override
    public void onDamage(Battle battle, Character attacker, Character defender, Attack attack, int damage) {
        totalDamageDealt += damage;
        System.out.println("[STATS] Daño total acumulado en la sesión: " + totalDamageDealt);
    }
}