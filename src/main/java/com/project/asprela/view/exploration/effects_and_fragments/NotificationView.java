package com.project.asprela.view.exploration.effects_and_fragments;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.designpatternutility.HeroListener;
import com.project.asprela.model.entities.InventoryChange;
import com.project.asprela.model.entities.Item;
import com.project.asprela.ui.GUI;

import java.util.ArrayList;
import java.util.List;

public class NotificationView implements HeroListener {

    private final GUI gui;
    private String pendingText = null;
    private long expiryTime = 0;
    private static final long DURATION_MS = 2800;

    public NotificationView(GUI gui) {
        this.gui = gui;
    }

    @Override
    public void onItemChange(Item item, InventoryChange change) {
        switch (change) {
            case ADDED -> {
                pendingText = "You have gained: " + item.getName();
            }
            case REMOVED -> {
                pendingText = "You have lost: " + item.getName();
            }
        }
        expiryTime = System.currentTimeMillis() + DURATION_MS;
    }

    public void checkIfNotificationActive() {
        if (System.currentTimeMillis() < expiryTime) {
            draw(gui, pendingText);
        }
    }

    public void draw(GUI gui, String text) {
        int boxX = 2;
        int boxY = 14;
        int width = 36;
        int height = 5;

        gui.drawRectangle(boxX, boxY, width, height);

        drawWrappedText(gui, boxX, boxY, width, height, text);
    }

    private void drawWrappedText(GUI gui, int boxX, int boxY, int width, int height, String fullText) {
        int maxTextWidth = width - 4;
        List<String> lines = wrapText(fullText, maxTextWidth);
        int totalLines = lines.size();
        int startY = boxY + (height - totalLines) / 2;

        for (int i = 0; i < lines.size(); i++) {
            gui.drawString(boxX + 2, startY + i, lines.get(i), TextColor.ANSI.YELLOW, TextColor.ANSI.BLACK);
        }
    }

    private List<String> wrapText(String text, int maxWidth) {
        List<String> lines = new ArrayList<>();
        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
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
