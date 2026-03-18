package rpg.decorator;

public class BasicAttack implements Attack {
    @Override
    public int getDamage() { return 10; }

    @Override
    public String getDescription() { return "Basic Attack"; }
}