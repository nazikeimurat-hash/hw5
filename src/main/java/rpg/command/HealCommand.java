package rpg.command;

public class HealCommand implements ActionCommand {
    private String heroName;

    public HealCommand(String heroName) {
        this.heroName = heroName;
    }

    @Override
    public void execute() {
        System.out.println("[Heal] " + heroName + " drinks a health potion (+20 HP).");
    }

    @Override
    public void undo() {
        System.out.println("[Undo] Healing effect reverted (-20 HP).");
    }
}