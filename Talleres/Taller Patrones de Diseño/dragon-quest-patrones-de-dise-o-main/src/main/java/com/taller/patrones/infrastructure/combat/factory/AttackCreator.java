package com.taller.patrones.infrastructure.combat.factory;
import com.taller.patrones.domain.Attack;

public interface AttackCreator {
    Attack createAttack();
}