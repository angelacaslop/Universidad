package com.taller.patrones.application.command;

import com.taller.patrones.application.observer.DamageListener;
import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;

import java.util.List;

public class AttackCommand implements BattleCommand {

    public record AttackHit(Attack attack, int damage) {}

    private final Battle battle;
    private final Character attacker;
    private final Character defender;
    private final Attack attack;
    private final List<AttackHit> hits;
    private final List<DamageListener> damageListeners;

    // Estado previo para poder revertir con exactitud
    private int previousDefenderHp;
    private int previousLastDamage;
    private String previousLastDamageTarget;
    private boolean wasFinished;
    private boolean executed = false;

    public AttackCommand(Battle battle,
                         Character attacker,
                         Character defender,
                         Attack attack,
                         List<AttackHit> hits,
                         List<DamageListener> damageListeners) {
        this.battle = battle;
        this.attacker = attacker;
        this.defender = defender;
        this.attack = attack;
        this.hits = List.copyOf(hits);
        this.damageListeners = damageListeners;
    }

    @Override
    public void execute() {
        if (executed) return;

        // 1. Guardar snapshot antes de mutar el estado
        previousDefenderHp = defender.getCurrentHp();
        previousLastDamage = battle.getLastDamage();
        previousLastDamageTarget = battle.getLastDamageTarget();
        wasFinished = battle.isFinished();

        String target = defender == battle.getPlayer() ? "player" : "enemy";
        int totalDamage = 0;

        if (hits.size() > 1) {
            battle.log(attacker.getName() + " usa " + attack.getName() + ":");
            for (AttackHit hit : hits) {
                if (!defender.isAlive()) break;
                defender.takeDamage(hit.damage());
                totalDamage += hit.damage();
                battle.log("  → " + hit.attack().getName() + " hace " + hit.damage() + " de daño a " + defender.getName());
                notifyListeners(hit.attack(), hit.damage());
            }
            battle.log("Total de " + attack.getName() + ": " + totalDamage + " de daño a " + defender.getName());
        } else if (hits.size() == 1) {
            AttackHit hit = hits.get(0);
            defender.takeDamage(hit.damage());
            totalDamage = hit.damage();
            battle.log(attacker.getName() + " usa " + hit.attack().getName() + " y hace " + hit.damage() + " de daño a " + defender.getName());
            notifyListeners(hit.attack(), hit.damage());
        }

        battle.setLastDamage(totalDamage, target);
        battle.switchTurn();
        if (!defender.isAlive()) {
            battle.finish(attacker.getName());
        }

        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) return;

        defender.setCurrentHp(previousDefenderHp);
        battle.setLastDamage(previousLastDamage, previousLastDamageTarget);
        battle.switchTurn();

        if (!wasFinished && battle.isFinished()) {
            battle.reopen();
        }

        battle.log("Deshacer: se revierte " + attack.getName() + " de " + attacker.getName());
        executed = false;
    }

    private void notifyListeners(Attack executedAttack, int damage) {
        for (DamageListener listener : damageListeners) {
            listener.onDamage(battle, attacker, defender, executedAttack, damage);
        }
    }
}