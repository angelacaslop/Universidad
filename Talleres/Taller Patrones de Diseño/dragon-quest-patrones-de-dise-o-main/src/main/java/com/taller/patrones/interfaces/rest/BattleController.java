package com.taller.patrones.interfaces.rest;
import com.taller.patrones.application.facade.BattleFacade;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;
import com.taller.patrones.interfaces.rest.adapter.ExternalBattleAdapter;
import com.taller.patrones.interfaces.rest.adapter.FighterFormatAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/battle")
@CrossOrigin(origins = "*")
public class BattleController {

    private final BattleFacade battleFacade = new BattleFacade();
    private final ExternalBattleAdapter externalAdapter = new FighterFormatAdapter();

    @PostMapping("/start")
    public ResponseEntity startBattle(@RequestBody(required = false) Map<String, String> body) {
        String playerName = body != null && body.containsKey("playerName") ? body.get("playerName") : null;
        String enemyName = body != null && body.containsKey("enemyName") ? body.get("enemyName") : null;

        var result = battleFacade.startBattle(playerName, enemyName);
        Battle battle = result.battle();

        return ResponseEntity.ok(Map.ofEntries(
                Map.entry("battleId", result.battleId()),
                Map.entry("player", toCharacterDto(battle.getPlayer())),
                Map.entry("enemy", toCharacterDto(battle.getEnemy())),
                Map.entry("currentTurn", battle.getCurrentTurn()),
                Map.entry("battleLog", battle.getBattleLog()),
                Map.entry("finished", battle.isFinished()),
                Map.entry("playerAttacks", battleFacade.getPlayerAttacks()),
                Map.entry("enemyAttacks", battleFacade.getEnemyAttacks()),
                Map.entry("lastDamage", 0),
                Map.entry("lastDamageTarget", ""),
                Map.entry("canUndo", false)
        ));
    }

    @PostMapping("/start/external")
    public ResponseEntity startBattleFromExternal(@RequestBody Map<String, Object> body) {
        Character player = externalAdapter.toPlayer(body);
        Character enemy = externalAdapter.toEnemy(body);

        var result = battleFacade.startBattleFromExternal(
                player.getName(), player.getMaxHp(), player.getAttack(),
                enemy.getName(), enemy.getMaxHp(), enemy.getAttack()
        );
        Battle battle = result.battle();

        return ResponseEntity.ok(Map.of(
                "battleId", result.battleId(),
                "player", toCharacterDto(battle.getPlayer()),
                "enemy", toCharacterDto(battle.getEnemy()),
                "currentTurn", battle.getCurrentTurn(),
                "battleLog", battle.getBattleLog(),
                "finished", battle.isFinished(),
                "playerAttacks", battleFacade.getPlayerAttacks(),
                "lastDamage", 0,
                "lastDamageTarget", "",
                "canUndo", false
        ));
    }

    @GetMapping("/{battleId}")
    public ResponseEntity getBattle(@PathVariable String battleId) {
        Battle battle = battleFacade.getBattle(battleId);
        if (battle == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(toBattleDto(battleId, battle));
    }

    @PostMapping("/{battleId}/attack")
    public ResponseEntity attack(@PathVariable String battleId,
                                                      @RequestBody Map<String, String> body) {
        String attackName = body != null && body.get("attack") != null ? body.get("attack") : "TACKLE";
        Battle battle = battleFacade.executeAttack(battleId, attackName);
        if (battle == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(toBattleDto(battleId, battle));
    }

    @PostMapping("/{battleId}/enemy-turn")
    public ResponseEntity enemyTurn(@PathVariable String battleId) {
        Battle battle = battleFacade.getBattle(battleId);
        if (battle == null) return ResponseEntity.notFound().build();
        if (battle.isPlayerTurn() || battle.isFinished()) {
            return ResponseEntity.ok(toBattleDto(battleId, battle));
        }

        var enemyAttacks = battleFacade.getEnemyAttacks();
        String attack = enemyAttacks.get((int) (Math.random() * enemyAttacks.size()));
        battle = battleFacade.executeAttack(battleId, attack);
        return ResponseEntity.ok(toBattleDto(battleId, battle));
    }

    @PostMapping("/{battleId}/undo")
    public ResponseEntity undo(@PathVariable String battleId) {
        Battle battle = battleFacade.getBattle(battleId);
        if (battle == null) return ResponseEntity.notFound().build();

        battleFacade.undoLastAttack(battleId);
        return ResponseEntity.ok(toBattleDto(battleId, battle));
    }

    private Map<String, Object> toBattleDto(String battleId, Battle battle) {
        return Map.of(
                "player", toCharacterDto(battle.getPlayer()),
                "enemy", toCharacterDto(battle.getEnemy()),
                "currentTurn", battle.getCurrentTurn(),
                "battleLog", battle.getBattleLog(),
                "finished", battle.isFinished(),
                "playerAttacks", battleFacade.getPlayerAttacks(),
                "lastDamage", battle.getLastDamage(),
                "lastDamageTarget", battle.getLastDamageTarget() != null ? battle.getLastDamageTarget() : "",
                "canUndo", battleFacade.canUndo(battleId)
        );
    }

    private Map<String, Object> toCharacterDto(Character c) {
        return Map.of(
                "name", c.getName(),
                "currentHp", c.getCurrentHp(),
                "maxHp", c.getMaxHp(),
                "hpPercentage", c.getHpPercentage(),
                "attack", c.getAttack(),
                "defense", c.getDefense(),
                "speed", c.getSpeed(),
                "alive", c.isAlive()
        );
    }
}