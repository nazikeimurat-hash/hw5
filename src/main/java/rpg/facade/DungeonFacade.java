package rpg.facade;
import rpg.hero.character.Character;

public class DungeonFacade {
    private PreparationSystem prep = new PreparationSystem();
    private BattleSystem battle = new BattleSystem();
    private RewardSystem reward = new RewardSystem();

    public void runDungeon(Character hero) {
        System.out.println("\n === DUNGEON RUN STARTED FOR " + hero.getName().toUpperCase() + " === ");
        prep.prepare(hero);
        battle.fight();
        reward.grantRewards(hero);
        System.out.println(" === DUNGEON RUN COMPLETED === \n");
    }
}