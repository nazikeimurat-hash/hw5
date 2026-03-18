package rpg.hero.character;
public class Mage extends Character {
    public Mage(String name) {
        this.name = name; this.hp = 80; this.baseDamage = 25;
    }
    @Override public void displayRole() { System.out.println("Mage " + name + " is ready!"); }
}