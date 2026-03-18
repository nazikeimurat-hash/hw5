package rpg.enemy.components;

public class Ability {
    private String name;
    private int damageMultiplier;
    private AbilityType type;

    public Ability(String name, int damageMultiplier, AbilityType type) {
        this.name = name;
        this.damageMultiplier = damageMultiplier;
        this.type = type;
    }
}