package rpg.raid;
import rpg.hero.character.Character;

public class UnitLeaf implements CombatNode {
    private Character character;
    public UnitLeaf(Character character) { this.character = character; }

    @Override public String getName() { return character.getName(); }
    @Override public void takeDamage(int amount) {
        character.reduceHp(amount);
        System.out.println(" " + character.getName() + " took " + amount + " damage. HP left: " + character.getHp());
    }
}