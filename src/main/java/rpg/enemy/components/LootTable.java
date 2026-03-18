package rpg.enemy.components;

import java.util.ArrayList;
import java.util.List;

public class LootTable {
    private List<LootItem> items = new ArrayList<>();

    public void addItem(LootItem item) {
        items.add(item);
    }
}