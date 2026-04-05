package rpg.chain;

import java.util.Random;

public class DodgeHandler extends DefenseHandler {
    @Override
    public void handleAttack(int damage) {
        if (new Random().nextInt(100) < 20) {
            System.out.println("-> Dodge: Hero dodged the attack! (0 damage)");
        } else if (nextHandler != null) {
            System.out.println("-> Dodge failed.");
            nextHandler.handleAttack(damage);
        }
    }
}