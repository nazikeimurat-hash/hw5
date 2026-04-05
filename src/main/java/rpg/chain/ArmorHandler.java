package rpg.chain;

public class ArmorHandler extends DefenseHandler {
    @Override
    public void handleAttack(int damage) {
        int reducedDamage = damage / 2;
        System.out.println("-> Armor: Attack power reduced by 50%. Remaining damage: " + reducedDamage);

        if (reducedDamage > 0 && nextHandler != null) {
            nextHandler.handleAttack(reducedDamage);
        }
    }
}