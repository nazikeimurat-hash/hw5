package rpg.enemy.factory;
import rpg.enemy.components.Ability;

public interface EnemyComponentFactory {
    Ability createAbility();
}