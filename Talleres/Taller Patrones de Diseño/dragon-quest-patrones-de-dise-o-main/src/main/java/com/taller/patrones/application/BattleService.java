package com.taller.patrones.application;

import com.taller.patrones.application.command.AttackCommand;
import com.taller.patrones.application.command.BattleCommand;
import com.taller.patrones.application.observer.AnalyticsDamageListener;
import com.taller.patrones.application.observer.AuditLogDamageListener;
import com.taller.patrones.application.observer.DamageListener;
import com.taller.patrones.application.observer.StatsDamageListener;
import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;
import com.taller.patrones.infrastructure.combat.CombatEngine;
import com.taller.patrones.infrastructure.persistence.BattleRepository;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BattleService {

    private final CombatEngine combatEngine = new CombatEngine();
    private final BattleRepository battleRepository = BattleRepository.getInstance(); // Singleton (Apartado 4)
    private final List<DamageListener> damageListeners = new ArrayList<>(); // Observer (Apartado 6)
    private final Map<String, Deque<BattleCommand>> commandHistory = new ConcurrentHashMap<>(); // Command (Apartado 7)

    public static final List<String> PLAYER_ATTACKS = List.of(
            "TACKLE", "SLASH", "FIREBALL", "ICE_BEAM", "POISON_STING", "THUNDER", "METEOR", "COMBO_TRIPLE"
    );
    public static final List<String> ENEMY_ATTACKS = List.of("TACKLE", "SLASH", "FIREBALL");

    public BattleService() {
        addDamageListener(new AnalyticsDamageListener());
        addDamageListener(new AuditLogDamageListener());
        addDamageListener(new StatsDamageListener());
    }

    public void addDamageListener(DamageListener listener) {
        damageListeners.add(listener);
    }

    public BattleStartResult startBattle(String playerName, String enemyName) {
        Character player = Character.builder()
                .name(playerName != null ? playerName : "Héroe")
                .maxHp(150)
                .attack(25)
                .defense(15)
                .speed(20)
                .characterClass("Guerrero")
                .equipment("Espada de Acero")
                .build();

        Character enemy = Character.builder()
                .name(enemyName != null ? enemyName : "Dragón")
                .maxHp(120)
                .attack(30)
                .defense(10)
                .speed(15)
                .characterClass("Jefe")
                .build();

        Battle battle = new Battle(player, enemy);
        String battleId = UUID.randomUUID().toString();
        battleRepository.save(battleId, battle);
        commandHistory.put(battleId, new ArrayDeque<>());

        return new BattleStartResult(battleId, battle);
    }

    public Battle getBattle(String battleId) {
        return battleRepository.findById(battleId);
    }

    public void executePlayerAttack(String battleId, String attackName) {
        Battle battle = battleRepository.findById(battleId);
        if (battle == null || battle.isFinished() || !battle.isPlayerTurn()) return;

        Attack attack = combatEngine.createAttack(attackName);
        executeAttack(battleId, battle, battle.getPlayer(), battle.getEnemy(), attack);
    }

    public void executeEnemyAttack(String battleId, String attackName) {
        Battle battle = battleRepository.findById(battleId);
        if (battle == null || battle.isFinished() || battle.isPlayerTurn()) return;

        Attack attack = combatEngine.createAttack(attackName != null ? attackName : "TACKLE");
        executeAttack(battleId, battle, battle.getEnemy(), battle.getPlayer(), attack);
    }

    private void executeAttack(String battleId, Battle battle, Character attacker,
                               Character defender, Attack attack) {
        List<AttackCommand.AttackHit> hits = new ArrayList<>();
        for (Attack subAttack : attack.flatten()) {
            int subDamage = combatEngine.calculateDamage(attacker, defender, subAttack);
            hits.add(new AttackCommand.AttackHit(subAttack, subDamage));
        }

        BattleCommand command = new AttackCommand(
                battle, attacker, defender, attack, hits, new ArrayList<>(damageListeners)
        );
        command.execute();
        commandHistory.computeIfAbsent(battleId, id -> new ArrayDeque<>()).push(command);
    }

    public boolean undoLastAttack(String battleId) {
        Battle battle = battleRepository.findById(battleId);
        if (battle == null) return false;

        Deque<BattleCommand> history = commandHistory.get(battleId);
        if (history == null || history.isEmpty()) return false;

        BattleCommand lastCommand = history.pop();
        lastCommand.undo();
        return true;
    }

    public boolean canUndo(String battleId) {
        Deque<BattleCommand> history = commandHistory.get(battleId);
        return history != null && !history.isEmpty();
    }

    public BattleStartResult startBattleFromExternal(String fighter1Name, int fighter1Hp, int fighter1Atk,
                                                     String fighter2Name, int fighter2Hp, int fighter2Atk) {
        Character player = Character.builder()
                .name(fighter1Name)
                .maxHp(fighter1Hp)
                .attack(fighter1Atk)
                .build();
        Character enemy = Character.builder()
                .name(fighter2Name)
                .maxHp(fighter2Hp)
                .attack(fighter2Atk)
                .build();
        Battle battle = new Battle(player, enemy);
        String battleId = UUID.randomUUID().toString();
        battleRepository.save(battleId, battle);
        commandHistory.put(battleId, new ArrayDeque<>());
        return new BattleStartResult(battleId, battle);
    }

    public record BattleStartResult(String battleId, Battle battle) {}
}