package rpg.adapter;
import rpg.hero.character.Character;

public class HeroCombatantAdapter implements Combatant {
    private Character hero;
    public HeroCombatantAdapter(Character hero) { this.hero = hero; }
    @Override public String getName() { return hero.getName(); }
    @Override public int getHealth() { return hero.getHp(); }
    @Override public void takeDamage(int damage) { hero.reduceHp(damage); }
    @Override public int attack() { return hero.dealDamage(); }
    @Override public boolean isAlive() { return hero.getHp() > 0; }
}