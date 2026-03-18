package rpg.enemy.ai;

import rpg.enemy.core.Stats;

public class AggressiveAI implements AIBehavior {
    @Override
    public int calculateDamage(Stats stats) {

        System.out.println("[Aggressive AI] attacks recklessly!");
        return stats.getAttack() + 5;
    }
}