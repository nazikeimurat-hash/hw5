package rpg.hero.character;
public class ArcherFactory implements CharacterFactory {
    @Override public Character createCharacter(String name) { return new Archer(name); }
}