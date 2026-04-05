package rpg.chain;

public class HpHandler extends DefenseHandler {
    @Override
    public void handleAttack(int damage) {
        System.out.println("-> HP: After all defenses, hero took " + damage + " damage!");
    }
}