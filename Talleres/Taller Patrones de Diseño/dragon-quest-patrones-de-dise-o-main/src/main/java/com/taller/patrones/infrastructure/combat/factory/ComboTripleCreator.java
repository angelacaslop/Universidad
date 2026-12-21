package com.taller.patrones.infrastructure.combat.factory;
import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.ComboAttack;
import java.util.List;
import java.util.function.Function;

public class ComboTripleCreator implements AttackCreator {

    private final Function<String, Attack> attackResolver;

    public ComboTripleCreator(Function<String, Attack> attackResolver) {
        this.attackResolver = attackResolver;
    }

    @Override
    public Attack createAttack() {
        return new ComboAttack("Combo Triple", List.of(
                attackResolver.apply("TACKLE"),
                attackResolver.apply("SLASH"),
                attackResolver.apply("FIREBALL")
        ));
    }
}