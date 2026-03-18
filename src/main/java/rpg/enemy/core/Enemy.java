package rpg.enemy.core;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.LootTable;


public class Enemy implements Cloneable {
    private String title;
    private EnemyType type;
    private Stats stats;
    private AIBehavior aiBehavior;
    private LootTable lootTable;


    public Enemy() {}

    public void setTitle(String title) { this.title = title; }
    public void setType(EnemyType type) { this.type = type; }
    public void setStats(Stats stats) { this.stats = stats; }
    public void setAiBehavior(AIBehavior aiBehavior) { this.aiBehavior = aiBehavior; }
    public void setLootTable(LootTable lootTable) { this.lootTable = lootTable; }



    public String getTitle() { return title; }

    public int getHealthPoints() { return stats != null ? stats.getHealth() : 0; }

    public void sufferDamage(int damage) {
        if (stats != null) {
            stats.setHealth(stats.getHealth() - damage);
        }
    }

    public int strikeTarget() {

        if (aiBehavior != null && stats != null) {
            return aiBehavior.calculateDamage(stats);
        }
        return stats != null ? stats.getAttack() : 0;
    }


    @Override
    public Enemy clone() {
        try {
            return (Enemy) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}