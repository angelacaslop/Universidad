package com.taller.patrones.interfaces.rest.adapter;
import com.taller.patrones.domain.Character;
import java.util.Map;

public interface ExternalBattleAdapter {
    Character toPlayer(Map<String, Object> externalData);
    Character toEnemy(Map<String, Object> externalData);
}