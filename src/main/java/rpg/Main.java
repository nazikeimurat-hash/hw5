package rpg;

import rpg.adapter.*;
import rpg.battle.BattleEngine;
import rpg.decorator.*;
import rpg.effect.*;
import rpg.enemy.builder.DragonBossBuilder;
import rpg.enemy.core.Enemy;
import rpg.enemy.director.EnemyDirector;
import rpg.facade.DungeonFacade;
import rpg.hero.character.*;
import rpg.hero.character.Character;
import rpg.hero.equipment.*;
import rpg.raid.*;
import rpg.skill.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    EPIC RPG SYSTEM STARTED ");
        System.out.println("==========================================\n");

        System.out.println("--- [1] HERO CREATION ---");
        Character arthur = new WarriorFactory().createCharacter("King Arthur");
        arthur.displayRole();

        EquipmentFactory medievalGear = new MedievalEquipmentFactory();
        System.out.println("Equipped with: " + medievalGear.createWeapon().getWeaponType() +
                " and " + medievalGear.createArmor().getArmorType());

        System.out.println("\n--- [2] DUNGEON FACADE ---");
        DungeonFacade dungeon = new DungeonFacade();
        dungeon.runDungeon(arthur);

        System.out.println("\n--- [3] BOSS SPAWN ---");
        Enemy dragonBoss = new EnemyDirector().construct(new DragonBossBuilder());
        System.out.println("A terrifying " + dragonBoss.getTitle() + " appears from the shadows!");

        System.out.println("\n--- [4] ATTACK DECORATOR ---");
        Attack customAttack = new CriticalAttackDecorator(new FireAttackDecorator(new BasicAttack()));
        System.out.println("Arthur's weapon is glowing: " + customAttack.getDescription());

        System.out.println("\n--- [5] RAID & SKILLS ---");
        Character merlin = new MageFactorry().createCharacter("Merlin");

        RaidGroup heroParty = new RaidGroup("Heroes of the Realm");
        heroParty.addMember(new UnitLeaf(arthur));
        heroParty.addMember(new UnitLeaf(merlin));

        RaidEngine raidEngine = new RaidEngine();
        raidEngine.simulateBossAttack(heroParty, 30);

        Skill fireMagic = new MagicSkill(new FireEffect());
        CombatNode bossNode = new UnitLeaf(new WarriorFactory().createCharacter(dragonBoss.getTitle()));
        fireMagic.cast(bossNode);

        System.out.println("\n--- [6] FINAL ADAPTER BATTLE ---");
        Combatant heroCombatant = new HeroCombatantAdapter(arthur);
        Combatant bossCombatant = new EnemyCombatantAdapter(dragonBoss);


        BattleEngine.getInstance().simulateBattle(heroCombatant, bossCombatant);

        System.out.println("\n==========================================");
        System.out.println("             GAME OVER    ");
        System.out.println("==========================================");
    }
}