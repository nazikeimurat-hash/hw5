package rpg.enemy.factory;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;

public class IceEnemyFactory implements EnemyComponentFactory {
    @Override
    public Ability createAbility() {
        return new Ability("Frost Nova", 12, AbilityType.MAGIC);
    }
}