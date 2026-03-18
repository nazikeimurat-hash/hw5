package rpg.skill;
import rpg.effect.EffectImplementor;
import rpg.raid.CombatNode;

public class SlashSkill extends Skill {
    public SlashSkill(EffectImplementor effect) { super(effect); }
    @Override public void cast(CombatNode target) {
        System.out.println("Performing a mighty Slash!");
        effect.applyEffect(target);
    }
}