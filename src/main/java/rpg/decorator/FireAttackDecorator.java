package rpg.decorator;

public class FireAttackDecorator extends AttackDecorator {
    public FireAttackDecorator(Attack decoratedAttack) { super(decoratedAttack); }

    @Override
    public int getDamage() { return super.getDamage() + 15; }

    @Override
    public String getDescription() { return super.getDescription() + " + Fire"; }
}