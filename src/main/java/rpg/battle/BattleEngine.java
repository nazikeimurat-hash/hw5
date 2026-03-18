package rpg.battle;

import rpg.adapter.Combatant;

public class BattleEngine {

    private static BattleEngine instance;

    private BattleEngine() {
        System.out.println("⚙️ Battle Engine Initialized...");
    }

    public static BattleEngine getInstance() {
        if (instance == null) {
            instance = new BattleEngine();
        }
        return instance;
    }

    public void simulateBattle(Combatant c1, Combatant c2) {
        System.out.println("\n⚔️ BATTLE STARTS: " + c1.getName() + " VS " + c2.getName() + " ⚔️");
        int round = 1;

        while (c1.isAlive() && c2.isAlive()) {
            System.out.println("\n--- Round " + round + " ---");

            int dmg1 = c1.attack();
            c2.takeDamage(dmg1);
            System.out.println(c1.getName() + " attacks for " + dmg1 + " damage! " + c2.getName() + " HP: " + Math.max(0, c2.getHealth()));

            if (!c2.isAlive()) break;

            int dmg2 = c2.attack();
            c1.takeDamage(dmg2);
            System.out.println(c2.getName() + " attacks for " + dmg2 + " damage! " + c1.getName() + " HP: " + Math.max(0, c1.getHealth()));

            round++;
        }

        System.out.println("\n BATTLE OVER ");
        if (c1.isAlive()) {
            System.out.println(c1.getName() + " is victorious!");
        } else {
            System.out.println(c2.getName() + " is victorious!");
        }
    }
}