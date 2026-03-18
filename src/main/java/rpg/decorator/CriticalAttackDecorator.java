package rpg.decorator;

public class CriticalAttackDecorator extends AttackDecorator {
    public CriticalAttackDecorator(Attack decoratedAttack) { super(decoratedAttack); }

    @Override
    public int getDamage() { return super.getDamage() * 2; }

    @Override
    public String getDescription() { return super.getDescription() + " (CRITICAL HIT! )"; }
}