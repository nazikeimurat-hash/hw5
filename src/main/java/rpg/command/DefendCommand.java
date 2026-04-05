package rpg.command;

public class DefendCommand implements ActionCommand {
    private String heroName;

    public DefendCommand(String heroName) {
        this.heroName = heroName;
    }

    @Override
    public void execute() {
        System.out.println("[Defend] " + heroName + " raises their shield.");
    }

    @Override
    public void undo() {
        System.out.println("[Undo] " + heroName + " lowers their shield (Defense removed).");
    }
}