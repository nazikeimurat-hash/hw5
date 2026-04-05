package rpg.arena;

import rpg.chain.DefenseHandler;
import rpg.command.ActionQueue;

public class ArenaFighter {
    private String name;
    private int hp;
    private ActionQueue actionQueue;
    private DefenseHandler defenseChain;

    public ArenaFighter(String name, int hp, ActionQueue queue, DefenseHandler chain) {
        this.name = name;
        this.hp = hp;
        this.actionQueue = queue;
        this.defenseChain = chain;
    }

    public void takeDamage(int damage) {
        System.out.println("\n[Arena] " + name + " is taking a hit (Incoming damage: " + damage + ")");
        defenseChain.handleAttack(damage);
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public ActionQueue getActionQueue() { return actionQueue; }
}