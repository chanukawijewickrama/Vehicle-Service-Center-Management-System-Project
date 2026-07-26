package servicecenter.datastructures;

import java.util.Stack;

public class UndoStack {
    Stack<String> undo;

    public UndoStack() {
        undo = new Stack<>();
    }

    public void push(String action) {
        undo.push(action);
        // System.out.println("  📝 Saved: " + action);
    }

    public void undo() {
        if (undo.isEmpty()) {
            System.out.println("  ❌ Nothing to undo!");
            return;
        }
        String action = undo.pop();
        System.out.println("  ↩️ Undo: " + action);
    }

    public void display() {
        if (undo.isEmpty()) {
            System.out.println("  No actions");
            return;
        }
        for (int i = undo.size() - 1; i >= 0; i--) {
            System.out.println("  " + (undo.size() - i) + ". " + undo.get(i));
        }
    }

    public int size() { return undo.size(); }
    public boolean isEmpty() { return undo.isEmpty(); }
}