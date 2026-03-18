package rpg.skill;
import rpg.effect.EffectImplementor;
import rpg.raid.CombatNode;

public abstract class Skill {
    protected EffectImplementor effect;
    public Skill(EffectImplementor effect) { this.effect = effect; }
    public abstract void cast(CombatNode target);
}