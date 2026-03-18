package rpg.enemy.factory;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;

public class ShadowEnemyFactory implements EnemyComponentFactory {
    @Override
    public Ability createAbility() {
        return new Ability("Shadow Strike", 20, AbilityType.MELEE);
    }
}