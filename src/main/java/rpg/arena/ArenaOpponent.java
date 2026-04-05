package rpg.arena;

public class ArenaOpponent {
    private String name;
    private int damage;

    public ArenaOpponent(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }
}