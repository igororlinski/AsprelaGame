package com.project.asprela.view.dialogue;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.model.dialogue.DialogueModel;
import com.project.asprela.ui.GUI;

import java.util.ArrayList;
import java.util.List;

public class DialogueView {
    private final DialogueModel model;

    public DialogueView(DialogueModel model) {
        this.model = model;
    }

    public void draw(GUI gui) {
        // not clearing the screen to preserve the exploration state in the background

        // draw a simple box at the bottom
        int boxX = 2;
        int boxY = 11;
        int width = 36;
        int height = 8;

        // background box
        gui.drawRectangle(boxX, boxY, width, height);

        // speaker name
        gui.drawString(boxX + 2, boxY + 1, model.getSpeakerName() + ":", TextColor.ANSI.CYAN, TextColor.ANSI.BLACK);

        if (model.isShowingOptions()) {
            drawOptions(gui, boxX, boxY);
        } else {
            drawWrappedText(gui, boxX, boxY, width, height);
        }
    }

    private void drawOptions(GUI gui, int boxX, int boxY) {
        int y = boxY + 3;
        var options = model.getDialogue().getOptions();

        if (options.size() > 0)
            gui.drawString(boxX + 2, y, "[UP] " + options.get(0).getText(), TextColor.ANSI.YELLOW, TextColor.ANSI.BLACK);

        if (options.size() > 1)
            gui.drawString(boxX + 2, y + 1, "[DOWN] " + options.get(1).getText(), TextColor.ANSI.YELLOW, TextColor.ANSI.BLACK);

        if (options.size() > 2)
            gui.drawString(boxX + 2, y + 2, "[RIGHT] " + options.get(2).getText(), TextColor.ANSI.YELLOW, TextColor.ANSI.BLACK);
    }

    private void drawWrappedText(GUI gui, int boxX, int boxY, int width, int height) {
        String fullText = model.getCurrentText();
        int maxTextWidth = width - 4; // Padding (2 on left + 2 on right)

        List<String> lines = wrapText(fullText, maxTextWidth);

        // Draw each line
        for (int i = 0; i < lines.size(); i++) {
            // boxY + 3 is the starting line for text
            // ensure we don't draw outside the box if text is long
            if (i < 3) {
                // dialogue text
                gui.drawString(boxX + 2, boxY + 3 + i, lines.get(i), TextColor.ANSI.WHITE, TextColor.ANSI.BLACK);
            }
        }
        // advance dialogue indicator
        gui.drawString(boxX + width - 9, boxY + height - 1, "[ENTER]", TextColor.ANSI.YELLOW, TextColor.ANSI.BLACK);
    }

    private List<String> wrapText(String text, int maxWidth) {
        List<String> lines = new ArrayList<>();
        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            // Check if adding the next word exceeds width
            if (currentLine.length() + word.length() + 1 > maxWidth) {
                lines.add(currentLine.toString());
                currentLine = new StringBuilder();
            }
            if (currentLine.length() > 0) {
                currentLine.append(" ");
            }
            currentLine.append(word);
        }
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }
        return lines;
    }
}