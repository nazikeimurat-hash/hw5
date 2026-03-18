package rpg.raid;

public class RaidEngine {
    public void simulateBossAttack(CombatNode target, int damage) {
        System.out.println("Boss unleashes a massive attack on " + target.getName() + "!");
        target.takeDamage(damage);
    }
}