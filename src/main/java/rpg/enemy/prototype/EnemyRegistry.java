package rpg.enemy.prototype;

import rpg.enemy.core.Enemy;
import java.util.HashMap;
import java.util.Map;

public class EnemyRegistry {
    private Map<String, Enemy> cache = new HashMap<>();

    public void addPrototype(String key, Enemy enemy) {
        cache.put(key, enemy);
    }

    public Enemy getClone(String key) {
        Enemy prototype = cache.get(key);
        if (prototype != null) {
            return prototype.clone();
        }
        return null;
    }
}