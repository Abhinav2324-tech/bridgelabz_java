/*
 * Medium: Use the Command pattern to append text and undo the latest
 * successful edit. Keep each edit's undo action independent.
 */
package com.bridgelabz.java_designpatterns;

import java.util.ArrayDeque;

public class UndoableTextEditor {
    interface Edit {
        void apply(StringBuilder text);
        void undo(StringBuilder text);
    }

    record Append(String addition) implements Edit {
        public void apply(StringBuilder text) {
            text.append(addition);
        }

        public void undo(StringBuilder text) {
            text.setLength(text.length() - addition.length());
        }
    }

    private final StringBuilder text = new StringBuilder();
    private final ArrayDeque<Edit> history = new ArrayDeque<>();

    void execute(Edit edit) {
        // Store the command only after its action completes.
        edit.apply(text);
        history.push(edit);
    }

    boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        history.element().undo(text);
        history.pop();
        return true;
    }

    public static void main(String[] args) {
        var editor = new UndoableTextEditor();
        editor.execute(new Append("Java"));
        editor.execute(new Append(" 21"));
        boolean undone = editor.undo();
        assert undone && editor.text.toString().equals("Java");
        System.out.println(editor.text);
    }
}
