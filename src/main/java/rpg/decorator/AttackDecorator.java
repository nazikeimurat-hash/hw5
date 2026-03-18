package rpg.decorator;

public abstract class AttackDecorator implements Attack {
    protected Attack decoratedAttack;

    public AttackDecorator(Attack decoratedAttack) {
        this.decoratedAttack = decoratedAttack;
    }

    @Override
    public int getDamage() { return decoratedAttack.getDamage(); }

    @Override
    public String getDescription() { return decoratedAttack.getDescription(); }
}