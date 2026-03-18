package rpg.hero.character;
public class Warrior extends Character {
    public Warrior(String name) {
        this.name = name; this.hp = 120; this.baseDamage = 15;
    }
    @Override public void displayRole() { System.out.println("Warrior " + name + " is ready!"); }
}