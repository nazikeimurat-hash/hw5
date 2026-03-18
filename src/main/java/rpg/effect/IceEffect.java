package rpg.effect;

import rpg.raid.CombatNode;

public class IceEffect implements EffectImplementor {
    @Override
    public void applyEffect(CombatNode target) {
        System.out.println("Applying ICE freeze to " + target.getName() + "!");
        target.takeDamage(15);
    }
}