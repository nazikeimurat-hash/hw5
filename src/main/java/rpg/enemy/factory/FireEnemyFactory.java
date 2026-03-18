package rpg.enemy.factory;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;

public class FireEnemyFactory implements EnemyComponentFactory {
    @Override
    public Ability createAbility() {
        return new Ability("Fireball", 15, AbilityType.MAGIC);
    }
}