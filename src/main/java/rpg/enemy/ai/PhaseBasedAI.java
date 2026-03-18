package rpg.enemy.ai;

import rpg.enemy.core.Stats;

public class PhaseBasedAI implements AIBehavior {
    @Override
    public int calculateDamage(Stats stats) {

        if (stats.getHealth() < 50) {
            System.out.println("[Phase AI] ENRAGED! The boss deals double damage!");
            return stats.getAttack() * 2;
        }
        System.out.println("[Phase AI] The boss attacks normally.");
        return stats.getAttack();
    }
}