package rpg.chain;

public class BlockHandler extends DefenseHandler {
    @Override
    public void handleAttack(int damage) {
        int blockedDamage = 5;
        int remainingDamage = damage - blockedDamage;
        System.out.println("-> Block: " + blockedDamage + " damage was blocked by the shield.");

        if (remainingDamage > 0 && nextHandler != null) {
            nextHandler.handleAttack(remainingDamage);
        }
    }
}