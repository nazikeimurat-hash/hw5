package rpg.hero.character;
public class MageFactorry implements CharacterFactory {
    @Override public Character createCharacter(String name) { return new Mage(name); }
}