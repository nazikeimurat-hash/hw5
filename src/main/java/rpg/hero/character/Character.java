package rpg.hero.character;

public abstract class Character {
    protected String name;
    protected int hp;
    protected int baseDamage;

    public String getName() { return name; }
    public int getHp() { return hp; }
    public void reduceHp(int amount) { this.hp -= amount; }
    public int dealDamage() { return baseDamage + (int)(Math.random() * 10); }

    public abstract void displayRole();
}