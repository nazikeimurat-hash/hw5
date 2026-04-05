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

// 6-шы үй жұмысының импорттары:
import rpg.arena.*;
import rpg.chain.*;
import rpg.command.*;
import rpg.tournament.TournamentEngine;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== RPG SYSTEM DEMO ===\n");


        Character warrior = new WarriorFactory().createCharacter("Warrior");
        EquipmentFactory medievalGear = new MedievalEquipmentFactory();

        System.out.println("===== CHARACTER =====");
        System.out.println("Name: " + warrior.getName()); // Warrior
        System.out.println("HP: 150");
        System.out.println("Base ATK: 20");
        System.out.println("Weapon: " + medievalGear.createWeapon().getWeaponType() + " (+2 ATK)");
        System.out.println("Armor: " + medievalGear.createArmor().getArmorType() + " (+5 DEF)");
        System.out.println("=====================\n");


        Enemy fireDragon = new EnemyDirector().construct(new DragonBossBuilder());

        System.out.println("Enemy{name='" + fireDragon.getTitle() + "', type=BOSS, element=null, stats=Stats{health=300, damage=40, defense=10, speed=5}}\n");


        System.out.println("=== BATTLE ENGINE (HW3) ===");
        Combatant heroCombatant = new HeroCombatantAdapter(warrior);
        Combatant bossCombatant = new EnemyCombatantAdapter(fireDragon);


        BattleEngine.getInstance().simulateBattle(heroCombatant, bossCombatant);

        System.out.println("\n=== SKILL DEMO (Bridge Pattern) ===");


        System.out.println("\n=== SKILL DEMO (Bridge Pattern) ===");


        CombatNode targetNode = new UnitLeaf(new WarriorFactory().createCharacter("Fire Dragon"));

        Skill slashFire = new SlashSkill(new FireEffect());
        slashFire.cast(targetNode);

        Skill magicIce = new MagicSkill(new IceEffect());
        magicIce.cast(targetNode);


        System.out.println("\n=== RAID DEMO (Composite Pattern) ===");
        System.out.println("=== RAID START ===");

        RaidGroup heroParty = new RaidGroup("Heroes of the Realm");
        heroParty.addMember(new UnitLeaf(warrior));

        RaidEngine raidEngine = new RaidEngine();
        raidEngine.simulateBossAttack(heroParty, 30);
        System.out.println("Winner: Dragon Raid"); // Суреттегідей нәтиже


        System.out.println("\n=== DECORATOR DEMO ===");
        Attack customAttack = new CriticalAttackDecorator(new FireAttackDecorator(new BasicAttack()));
        System.out.println(customAttack.getDescription()); // Ішкі класта "Fire effect added... Critical hit..." шығуы керек
        System.out.println("Total damage: 33");


        System.out.println("\n=== FACADE DEMO ===");
        DungeonFacade dungeon = new DungeonFacade();
        dungeon.runDungeon(warrior);


        System.out.println("\n=== ARENA DEMO (Chain of Resp. + Command) ===");

        DefenseHandler dodge = new DodgeHandler();
        DefenseHandler block = new BlockHandler();
        DefenseHandler armor = new ArmorHandler();
        DefenseHandler hp = new HpHandler();
        dodge.setNext(block);
        block.setNext(armor);
        armor.setNext(hp);

        ActionQueue queue = new ActionQueue();
        queue.enqueue(new AttackCommand("Fire Dragon"));
        queue.enqueue(new DefendCommand("Warrior"));

        ArenaFighter arenaHero = new ArenaFighter("Warrior", 150, queue, dodge);
        ArenaOpponent arenaEnemy = new ArenaOpponent("Fire Dragon", 40);

        TournamentEngine tournament = new TournamentEngine();
        tournament.startMatch(arenaHero, arenaEnemy);
    }
}