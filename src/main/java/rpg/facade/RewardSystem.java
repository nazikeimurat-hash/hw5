package rpg.facade;
import rpg.hero.character.Character;

public class RewardSystem {
    public void grantRewards(Character hero) {
        System.out.println("[Reward] Calculating loot... " + hero.getName() + " received 500 Gold and an Epic Helmet!");
    }
}