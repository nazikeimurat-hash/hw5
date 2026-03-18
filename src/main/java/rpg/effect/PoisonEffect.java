package rpg.effect;

import rpg.raid.CombatNode;

public class PoisonEffect implements EffectImplementor {
    @Override
    public void applyEffect(CombatNode target) {
        System.out.println("Applying toxic POISON to " + target.getName() + "!");
        target.takeDamage(10);
    }
}