package com.taller.patrones.domain;
import java.util.ArrayList;
import java.util.List;

public class ComboAttack extends Attack {

    private final List<Attack> attacks;

    public ComboAttack(String name, List<Attack> attacks) {
        super(name, 0, validateAndFirstType(attacks));
        this.attacks = List.copyOf(attacks);
    }

    private static AttackType validateAndFirstType(List<Attack> attacks) {
        if (attacks == null || attacks.isEmpty()) {
            throw new IllegalArgumentException("Un combo debe contener al menos un ataque");
        }
        return attacks.get(0).getType();
    }

    public List<Attack> getAttacks() {
        return attacks;
    }

    @Override
    public int getBasePower() {
        return attacks.stream().mapToInt(Attack::getBasePower).sum();
    }

    @Override
    public List<Attack> flatten() {
        List<Attack> result = new ArrayList<>();
        for (Attack attack : attacks) {
            result.addAll(attack.flatten());
        }
        return result;
    }
}