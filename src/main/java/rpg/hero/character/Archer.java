package rpg.hero.character;
public class Archer extends Character {
    public Archer(String name) {
        this.name = name; this.hp = 100; this.baseDamage = 20;
    }
    @Override public void displayRole() { System.out.println("Archer " + name + " is ready!"); }
}