package com.taller.patrones.interfaces.rest.adapter;
import com.taller.patrones.domain.Character;
import java.util.Map;

public class FighterFormatAdapter implements ExternalBattleAdapter {

    @Override
    public Character toPlayer(Map<String, Object> body) {
        return Character.builder()
                .name((String) body.getOrDefault("fighter1_name", "Héroe"))
                .maxHp(((Number) body.getOrDefault("fighter1_hp", 150)).intValue())
                .attack(((Number) body.getOrDefault("fighter1_atk", 25)).intValue())
                .defense(15)
                .speed(20)
                .build();
    }

    @Override
    public Character toEnemy(Map<String, Object> body) {
        return Character.builder()
                .name((String) body.getOrDefault("fighter2_name", "Dragón"))
                .maxHp(((Number) body.getOrDefault("fighter2_hp", 120)).intValue())
                .attack(((Number) body.getOrDefault("fighter2_atk", 30)).intValue())
                .defense(10)
                .speed(15)
                .build();
    }
}