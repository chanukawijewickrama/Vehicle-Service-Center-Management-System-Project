package servicecenter.datastructures;

import java.util.Stack;

public class UndoStack {
    private Stack<String> undoStack;
    private Stack<String> redoStack;
    private int maxSize;

    // Constructor with default max size
    public UndoStack() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        this.maxSize = 50;
    }

    // Constructor with custom max size
    public UndoStack(int maxSize) {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        this.maxSize = maxSize;
    }

    // Push action to undo stack
    public void pushAction(String action) {
        if (undoStack.size() >= maxSize) {
            // Remove oldest action if stack is full
            undoStack.remove(0);
        }
        undoStack.push(action);
        // Clear redo stack when new action is performed
        redoStack.clear();
    }

    // Undo last action
    public String undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return null;
        }
        String action = undoStack.pop();
        redoStack.push(action);
        return "Undo: " + action;
    }

    // Redo last undone action
    public String redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return null;
        }
        String action = redoStack.pop();
        undoStack.push(action);
        return "Redo: " + action;
    }

    // Get undo stack size
    public int getUndoSize() {
        return undoStack.size();
    }

    // Get redo stack size
    public int getRedoSize() {
        return redoStack.size();
    }

    // Check if undo is available
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    // Check if redo is available
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    // Clear all stacks
    public void clear() {
        undoStack.clear();
        redoStack.clear();
    }

    // Display undo history
    public void displayUndoHistory() {
        if (undoStack.isEmpty()) {
            System.out.println("No actions in undo history.");
            return;
        }

        System.out.println("=== Undo History ===");
        for (int i = undoStack.size() - 1; i >= 0; i--) {
            System.out.println((undoStack.size() - i) + ". " + undoStack.get(i));
        }
    }

    // Get max size
    public int getMaxSize() {
        return maxSize;
    }

    // Set max size
    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }
}