package rpg.enemy.components;

public class LootItem {
    private String itemName;
    private double dropChance;

    public LootItem(String itemName, double dropChance) {
        this.itemName = itemName;
        this.dropChance = dropChance;
    }
}