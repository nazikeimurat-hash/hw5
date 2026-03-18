package rpg.enemy.factory;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;

public class PoisonEnemyFactory implements EnemyComponentFactory {
    @Override
    public Ability createAbility() {
        return new Ability("Toxic Spit", 10, AbilityType.RANGED);
    }
}