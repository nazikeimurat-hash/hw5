package rpg.effect;

import rpg.raid.CombatNode;

public class FireEffect implements EffectImplementor {
    @Override
    public void applyEffect(CombatNode target) {
        System.out.println("Applying FIRE burn to " + target.getName() + "!");
        target.takeDamage(20);
    }
}