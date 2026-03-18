package rpg.enemy.builder;

import rpg.enemy.core.Enemy;

public interface EnemyBuilder {
    void reset();
    void buildTitle();
    void buildType();
    void buildStats();
    void buildAI();
    void buildLoot();
    Enemy getResult();
}