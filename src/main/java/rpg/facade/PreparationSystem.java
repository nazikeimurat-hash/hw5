package rpg.facade;
import rpg.hero.character.Character;

public class PreparationSystem {
    public void prepare(Character hero) {
        System.out.println("[Preparation] Equipping gear and applying buffs to " + hero.getName() + "...");
    }
}