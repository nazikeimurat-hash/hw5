package rpg.decorator;

public class PoisonAttackDecorator extends AttackDecorator {
    public PoisonAttackDecorator(Attack decoratedAttack) { super(decoratedAttack); }

    @Override
    public int getDamage() { return super.getDamage() + 5; }

    @Override
    public String getDescription() { return super.getDescription() + " + Poison"; }
}