package rpg.enemy.ai;

import rpg.enemy.core.Stats;


public interface AIBehavior {
    int calculateDamage(Stats stats);
}