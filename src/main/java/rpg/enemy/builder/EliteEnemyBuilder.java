package rpg.enemy.builder;

import rpg.enemy.ai.DefensiveAI;
import rpg.enemy.components.LootItem;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Enemy;
import rpg.enemy.core.EnemyType;
import rpg.enemy.core.Stats;

public class EliteEnemyBuilder implements EnemyBuilder {
    private Enemy enemy;

    public EliteEnemyBuilder() { this.reset(); }

    @Override public void reset() { this.enemy = new Enemy(); }
    @Override public void buildTitle() { enemy.setTitle("Armored Orc"); }
    @Override public void buildType() { enemy.setType(EnemyType.ELITE); }
    @Override public void buildStats() { enemy.setStats(new Stats(80, 10)); } // HP: 80, Damage: 10
    @Override public void buildAI() { enemy.setAiBehavior(new DefensiveAI()); }

    @Override
    public void buildLoot() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Steel Sword", 0.3));
        enemy.setLootTable(loot);
    }

    @Override public Enemy getResult() { return this.enemy; }
}