package com.taller.patrones.application.facade;

import com.taller.patrones.application.BattleService;
import com.taller.patrones.domain.Battle;

import java.util.List;

public class BattleFacade {

    private final BattleService battleService;

    public BattleFacade() {
        this(new BattleService());
    }

    public BattleFacade(BattleService battleService) {
        this.battleService = battleService;
    }

    public BattleStartResult startBattle(String playerName, String enemyName) {
        BattleService.BattleStartResult result = battleService.startBattle(playerName, enemyName);
        return new BattleStartResult(result.battleId(), result.battle());
    }

    public BattleStartResult startBattleFromExternal(String fighter1Name, int fighter1Hp, int fighter1Atk,
                                                     String fighter2Name, int fighter2Hp, int fighter2Atk) {
        BattleService.BattleStartResult result = battleService.startBattleFromExternal(
                fighter1Name, fighter1Hp, fighter1Atk,
                fighter2Name, fighter2Hp, fighter2Atk
        );
        return new BattleStartResult(result.battleId(), result.battle());
    }

    public Battle executeAttack(String battleId, String attackName) {
        Battle battle = battleService.getBattle(battleId);
        if (battle == null || battle.isFinished()) {
            return battle;
        }

        if (battle.isPlayerTurn()) {
            battleService.executePlayerAttack(battleId, attackName);
        } else {
            battleService.executeEnemyAttack(battleId, attackName);
        }
        return battleService.getBattle(battleId);
    }

    public Battle getBattle(String battleId) {
        return battleService.getBattle(battleId);
    }

    public boolean undoLastAttack(String battleId) {
        return battleService.undoLastAttack(battleId);
    }

    public boolean canUndo(String battleId) {
        return battleService.canUndo(battleId);
    }

    public List<String> getPlayerAttacks() {
        return BattleService.PLAYER_ATTACKS;
    }

    public List<String> getEnemyAttacks() {
        return BattleService.ENEMY_ATTACKS;
    }

    public record BattleStartResult(String battleId, Battle battle) {}
}