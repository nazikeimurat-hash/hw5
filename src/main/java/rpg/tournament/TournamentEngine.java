package rpg.tournament;

import rpg.arena.ArenaFighter;
import rpg.arena.ArenaOpponent;
import rpg.arena.TournamentResult;

public class TournamentEngine {
    public void startMatch(ArenaFighter fighter, ArenaOpponent opponent) {
        System.out.println("=== TOURNAMENT STARTED: " + fighter.getName() + " VS " + opponent.getName() + " ===");

        fighter.getActionQueue().executeAll();

        System.out.println("\n--- Opponent's Turn ---");
        fighter.takeDamage(opponent.getDamage());

        new TournamentResult().showWinner(fighter.getName());
    }
}