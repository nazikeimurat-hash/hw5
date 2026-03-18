package rpg.skill;
import rpg.effect.EffectImplementor;
import rpg.raid.CombatNode;

public class MagicSkill extends Skill {
    public MagicSkill(EffectImplementor effect) { super(effect); }
    @Override public void cast(CombatNode target) {
        System.out.println("Casting a powerful Magic Spell!");
        effect.applyEffect(target);
    }
}