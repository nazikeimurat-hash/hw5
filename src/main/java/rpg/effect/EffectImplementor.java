package rpg.effect;

import rpg.raid.CombatNode;

public interface EffectImplementor {
    void applyEffect(CombatNode target);
}