package rpg.command;

public class AttackCommand implements ActionCommand {
    private String targetName;

    public AttackCommand(String targetName) {
        this.targetName = targetName;
    }

    @Override
    public void execute() {
        System.out.println("[Attack] Hero attacks the enemy " + targetName + "!");
    }

    @Override
    public void undo() {
        System.out.println("[Undo] Attack reverted. " + targetName + " restored HP.");
    }
}