package rpg.enemy.builder;

import rpg.enemy.ai.PhaseBasedAI;
import rpg.enemy.components.LootItem;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Enemy;
import rpg.enemy.core.EnemyType;
import rpg.enemy.core.Stats;

public class DragonBossBuilder implements EnemyBuilder {
    private Enemy enemy;

    public DragonBossBuilder() { this.reset(); }

    @Override public void reset() { this.enemy = new Enemy(); }
    @Override public void buildTitle() { enemy.setTitle("Infernal Dragon Boss"); }
    @Override public void buildType() { enemy.setType(EnemyType.BOSS); }
    @Override public void buildStats() { enemy.setStats(new Stats(150, 20)); } // HP: 150, Damage: 20
    @Override public void buildAI() { enemy.setAiBehavior(new PhaseBasedAI()); }

    @Override
    public void buildLoot() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Dragon Scale", 0.1));
        loot.addItem(new LootItem("Legendary Gold", 1.0));
        enemy.setLootTable(loot);
    }

    @Override public Enemy getResult() { return this.enemy; }
}