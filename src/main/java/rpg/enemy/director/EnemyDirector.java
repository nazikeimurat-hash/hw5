package rpg.enemy.director;

import rpg.enemy.builder.EnemyBuilder;
import rpg.enemy.core.Enemy;

public class EnemyDirector {
    public Enemy construct(EnemyBuilder builder) {
        builder.reset();
        builder.buildTitle();
        builder.buildType();
        builder.buildStats();
        builder.buildAI();
        builder.buildLoot();
        return builder.getResult();
    }
}