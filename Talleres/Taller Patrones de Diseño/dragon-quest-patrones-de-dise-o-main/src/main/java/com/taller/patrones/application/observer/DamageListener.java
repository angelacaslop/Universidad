// Apartado 6, observer
package com.taller.patrones.application.observer;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;

public interface DamageListener {
    void onDamage(Battle battle, Character attacker, Character defender, Attack attack, int damage);
}