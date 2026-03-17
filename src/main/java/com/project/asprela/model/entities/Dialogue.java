package com.project.asprela.model.entities;

import java.util.Collections;
import java.util.List;

public class Dialogue
{
    private final List<String> lines;
    private final List<DialogueOption> options;

    // no choices constructor
    public Dialogue(List<String> lines) {
        this(lines, Collections.emptyList());
    }

    // branching dialogue
    public Dialogue(List<String> lines, List<DialogueOption> options) {
        this.lines = lines;
        this.options = options;
    }

    public String getLine(int index) {
        if (index >= 0 && index < lines.size()) {
            return lines.get(index);
        }
        return "";
    }

    public int getLength() {
        return lines.size();
    }

    public List<DialogueOption> getOptions() {
        return options;
    }

    public boolean hasOptions() {
        return !options.isEmpty();
    }
}
