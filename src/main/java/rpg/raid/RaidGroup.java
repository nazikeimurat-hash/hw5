package rpg.raid;
import java.util.ArrayList;
import java.util.List;

public class RaidGroup implements CombatNode {
    private String groupName;
    private List<CombatNode> members = new ArrayList<>();

    public RaidGroup(String groupName) { this.groupName = groupName; }
    public void addMember(CombatNode node) { members.add(node); }

    @Override public String getName() { return groupName; }
    @Override public void takeDamage(int amount) {
        System.out.println(" " + groupName + " is hit by an AOE attack!");
        for (CombatNode member : members) {
            member.takeDamage(amount);
        }
    }
}