package rpg.command;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ActionQueue {
    private Queue<ActionCommand> queue = new LinkedList<>();
    private Stack<ActionCommand> history = new Stack<>();

    public void enqueue(ActionCommand command) {
        queue.add(command);
        System.out.println("Action added to queue.");
    }

    public void executeAll() {
        System.out.println("--- Executing Action Queue ---");
        while (!queue.isEmpty()) {
            ActionCommand cmd = queue.poll();
            cmd.execute();
            history.push(cmd);
        }
    }

    public void undoLast() {
        if (!history.isEmpty()) {
            ActionCommand cmd = history.pop();
            cmd.undo();
        } else {
            System.out.println("No actions in history to undo.");
        }
    }
}