package com.taller.patrones.infrastructure.combat;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Character;
import com.taller.patrones.infrastructure.combat.factory.*;
import com.taller.patrones.infrastructure.combat.strategy.*;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class CombatEngine {

    private final Map<String, AttackCreator> attackFactories = new HashMap<>();
    private final Map<Attack.AttackType, DamageStrategy> damageStrategies = new EnumMap<>(Attack.AttackType.class);

    public CombatEngine() {
        registerAttack("TACKLE", () -> new Attack("Tackle", 40, Attack.AttackType.NORMAL));
        registerAttack("SLASH", () -> new Attack("Slash", 55, Attack.AttackType.NORMAL));
        registerAttack("FIREBALL", () -> new Attack("Fireball", 80, Attack.AttackType.SPECIAL));
        registerAttack("ICE_BEAM", () -> new Attack("Ice Beam", 70, Attack.AttackType.SPECIAL));
        registerAttack("POISON_STING", () -> new Attack("Poison Sting", 20, Attack.AttackType.STATUS));
        registerAttack("THUNDER", () -> new Attack("Thunder", 90, Attack.AttackType.SPECIAL));
        registerAttack("METEOR", new MeteorCreator());
        registerAttack("COMBO_TRIPLE", new ComboTripleCreator(this::createAttack)); // Composite (Apartado 9)

        damageStrategies.put(Attack.AttackType.NORMAL, new NormalDamageStrategy());
        damageStrategies.put(Attack.AttackType.SPECIAL, new SpecialDamageStrategy());
        damageStrategies.put(Attack.AttackType.STATUS, new StatusDamageStrategy());
        damageStrategies.put(Attack.AttackType.CRITICAL, new CriticalDamageStrategy());
    }

    public void registerAttack(String key, AttackCreator creator) {
        attackFactories.put(key.toUpperCase(), creator);
    }

    public Attack createAttack(String name) {
        String key = name != null ? name.toUpperCase() : "";
        AttackCreator creator = attackFactories.getOrDefault(
                key,
                () -> new Attack("Golpe", 30, Attack.AttackType.NORMAL)
        );
        return creator.createAttack();
    }

    public int calculateDamage(Character attacker, Character defender, Attack attack) {
        int totalDamage = 0;
        for (Attack singleAttack : attack.flatten()) {
            DamageStrategy strategy = damageStrategies.get(singleAttack.getType());
            if (strategy != null) {
                totalDamage += strategy.calculate(attacker, defender, singleAttack);
            }
        }
        return totalDamage;
    }
}