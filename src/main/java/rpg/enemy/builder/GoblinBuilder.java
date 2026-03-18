package rpg.enemy.builder;

import rpg.enemy.ai.AggressiveAI;
import rpg.enemy.components.LootItem;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Enemy;
import rpg.enemy.core.EnemyType;
import rpg.enemy.core.Stats;

public class GoblinBuilder implements EnemyBuilder {
    private Enemy enemy;

    public GoblinBuilder() { this.reset(); }

    @Override public void reset() { this.enemy = new Enemy(); }
    @Override public void buildTitle() { enemy.setTitle("Sneaky Goblin"); }
    @Override public void buildType() { enemy.setType(EnemyType.GOBLIN); }
    @Override public void buildStats() { enemy.setStats(new Stats(40, 5)); } // HP: 40, Damage: 5
    @Override public void buildAI() { enemy.setAiBehavior(new AggressiveAI()); }

    @Override
    public void buildLoot() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Goblin Ear", 0.5));
        enemy.setLootTable(loot);
    }

    @Override public Enemy getResult() { return this.enemy; }
}