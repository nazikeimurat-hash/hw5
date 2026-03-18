package rpg.adapter;

// 1. Импортты түзеттік (core папкасы қосылды)
import rpg.enemy.core.Enemy;

public class EnemyCombatantAdapter implements Combatant {

    private final Enemy enemy;

    public EnemyCombatantAdapter(Enemy enemy) {
        this.enemy = enemy;
    }

    @Override
    public String getName() {
        // Сіздің Enemy класыңызда бұл әдіс getTitle() деп аталады
        return enemy.getTitle();
    }

    @Override
    public int getHealth() {

        return enemy.getHealthPoints();
    }

    @Override
    public void takeDamage(int damage) {

        enemy.sufferDamage(damage);
    }

    @Override
    public int attack() {

        return enemy.strikeTarget();
    }

    @Override
    public boolean isAlive() {

        return enemy.getHealthPoints() > 0;
    }
}