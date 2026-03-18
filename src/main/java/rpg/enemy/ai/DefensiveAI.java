package rpg.enemy.ai;

import rpg.enemy.core.Stats;

public class DefensiveAI implements AIBehavior {
    @Override
    public int calculateDamage(Stats stats) {

        System.out.println("[Defensive AI] strikes carefully.");
        return stats.getAttack();
    }
}