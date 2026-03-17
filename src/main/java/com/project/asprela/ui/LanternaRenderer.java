package com.project.asprela.ui;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.project.asprela.model.entities.Item;

import java.io.IOException;
import java.util.List;

public class LanternaRenderer implements GUI {

    private final Screen screen;

    public LanternaRenderer(Screen screen) {
        this.screen = screen;
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF)
            return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.Character
                && keyStroke.getCharacter() == 'i')
            return ACTION.INVENTORY;

        if (keyStroke.getKeyType() == KeyType.Character
                && keyStroke.getCharacter() == 'e')
            return ACTION.INTERACT;

        return switch (keyStroke.getKeyType()) {
            case ArrowUp -> ACTION.UP;
            case ArrowRight -> ACTION.RIGHT;
            case ArrowDown -> ACTION.DOWN;
            case ArrowLeft -> ACTION.LEFT;
            case Enter -> ACTION.SELECT;
            default -> ACTION.NONE;
        };
    }

    @Override
    public void drawEnemy(int x, int y, char symbol, TextColor color) {
        drawChar(x, y, symbol, color);
    }

    @Override
    public void drawHero(int x, int y, char symbol, TextColor color) {
        drawChar(x, y, symbol, color);
    }

    @Override
    public void drawItem(int x, int y, char symbol, TextColor color) {
        drawChar(x, y, symbol, color);
    }

    @Override
    public void drawNPC(int x, int y, char symbol, TextColor color) {
        drawChar(x, y, symbol, color);
    }

    @Override
    public void drawWall(int x, int y) {
        drawChar(x, y, '#', TextColor.ANSI.WHITE);
    }

    @Override
    public void drawFloor(int x, int y) {
        drawChar(x, y, ' ', TextColor.ANSI.DEFAULT);
    }

    @Override
    public void drawSpike(int x, int y) {
        drawChar(x, y, '^', TextColor.ANSI.WHITE);
    }


    @Override
    public void drawMarker(int x, int y) {
        drawChar(x, y, '!', TextColor.ANSI.RED);
    }

    private void drawChar(int x, int y, char c, TextColor fg) {
        screen.setCharacter(x, y, new TextCharacter(c, fg, TextColor.ANSI.DEFAULT));
    }

    @Override
    public void drawString(int x, int y, String text, TextColor fg, TextColor bg) {
        for (int i = 0; i < text.length(); i++) {
            screen.setCharacter(x + i, y, new TextCharacter(text.charAt(i), fg, bg));
        }
    }

    @Override
    public void drawInventory(List<Item> items) {
        clear();

        TextGraphics tg = screen.newTextGraphics();

        int startX = 2;
        int startY = 1;

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString(startX, startY, "=== INVENTORY ===");

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            tg.setForegroundColor(item.getColor().toLanterna());
            tg.putString(startX, startY + 2 + i, item.getName());
        }

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString(startX, startY + 15, "ESC — return");
    }

    @Override
    public void drawCombatResult(boolean critical, boolean success, int enemyMaxHP, int enemyHP, int heroHP, int damageDealt) {
        clear();
        TextGraphics tg = screen.newTextGraphics();

        if (critical) {
            tg.setForegroundColor(TextColor.ANSI.MAGENTA);
            drawCentered(tg, "Critical hit!", 5);
        } else if (success) {
            tg.setForegroundColor(TextColor.ANSI.GREEN);
            drawCentered(tg, "You hit the enemy!", 5);
        } else {
            tg.setForegroundColor(TextColor.ANSI.RED);
            drawCentered(tg, "You missed!", 5);
        }

        if (success) {
            tg.setForegroundColor(TextColor.ANSI.RED);
            drawCentered(tg, "Damage rolled: " + damageDealt, 7);
        }

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        drawCentered(tg, "Enemy HP: " + enemyHP + "/" + enemyMaxHP, 8);

        tg.setForegroundColor(TextColor.ANSI.CYAN_BRIGHT);
        drawCentered(tg, "ENTER — continue", 10);
    }

    @Override
    public void drawEnemyAttack(int damage, int heroHP) {
        clear();
        TextGraphics tg = screen.newTextGraphics();

        tg.setForegroundColor(TextColor.ANSI.RED);
        drawCentered(tg, "Enemy hit you!", 5);
        String hearts = "-" + "♥".repeat(Math.max(0, damage));
        drawCentered(tg, hearts, 6);

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        drawCentered(tg, "Your HP: " + heroHP, 7);
        drawCentered(tg, "ENTER — continue", 9);
    }

    @Override
    public void drawCombatMashing(
            char targetKey,
            int pressCount,
            int requiredPresses,
            double remainingTime
    ) {
        clear();
        TextGraphics tg = screen.newTextGraphics();

        tg.setForegroundColor(TextColor.ANSI.CYAN_BRIGHT);
        drawCentered(tg, "PRESS:", 4);

        tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        drawCentered(tg, String.valueOf(Character.toUpperCase(targetKey)), 5);

        tg.setForegroundColor(remainingTime <= 1.0 && pressCount < requiredPresses ? TextColor.ANSI.RED : TextColor.ANSI.WHITE);

        drawCentered(tg, String.format("Time left: %.1fs", remainingTime), 7);

        tg.setForegroundColor(TextColor.ANSI.GREEN);
        drawCentered(tg, "Presses: " + pressCount + "/" + requiredPresses,9);
    }


    @Override
    public String readNextChar() throws IOException {
        KeyStroke ks = screen.pollInput();
        if (ks == null) return null;

        if (ks.getKeyType() == KeyType.Character)
            return String.valueOf(ks.getCharacter());

        return null;
    }

    private void drawCentered(TextGraphics tg, String text, int y) {
        int x = Math.max(0, (screen.getTerminalSize().getColumns() - text.length()) / 2);
        tg.putString(x, y, text);
    }

    @Override
    public void drawHearts(int maxHealth, int startY, int currentHealth, TextColor color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(color);

        final int HEARTS_PER_ROW = 6;

        int columns = screen.getTerminalSize().getColumns();
        int rows = (int) Math.ceil(maxHealth / (double) HEARTS_PER_ROW);

        int heartsLeft = currentHealth;

        for (int row = 0; row < rows; row++) {
            int maxInThisRow = Math.min(
                    HEARTS_PER_ROW,
                    maxHealth - row * HEARTS_PER_ROW
            );

            int heartsInThisRow = Math.min(maxInThisRow, heartsLeft);
            heartsLeft -= heartsInThisRow;

            int y = startY + row;

            if (heartsInThisRow > 0) {
                int x = columns - maxInThisRow + (maxInThisRow - heartsInThisRow);

                String hearts = "♥".repeat(heartsInThisRow);
                tg.putString(x, y, hearts);
            }
        }
    }

    @Override
    public void drawDeath() {
        clear();
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.ANSI.RED);
        drawCentered(tg, "YOU DIED", 6);
        tg.setForegroundColor(TextColor.ANSI.WHITE);
        drawCentered(tg, "THE END", 7);

        try {
            refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    @Override
    public int getWidth() {
        return screen.getTerminalSize().getColumns();
    }

    @Override
    public int getHeight() {
        return screen.getTerminalSize().getRows();
    }

    @Override
    public void drawRectangle(int x, int y, int width, int height) {
        // Define colors
        TextColor borderColor = TextColor.ANSI.WHITE;
        TextColor fillerColor = TextColor.ANSI.BLACK; // Background color

        // fill the background
        TextCharacter filler = new TextCharacter(' ', borderColor, fillerColor);
        for (int row = y; row < y + height; row++) {
            for (int col = x; col < x + width; col++) {
                screen.setCharacter(col, row, filler);
            }
        }

        // borders
        TextCharacter horizontal = new TextCharacter('-', borderColor, fillerColor);
        TextCharacter vertical = new TextCharacter('|', borderColor, fillerColor);
        TextCharacter corner = new TextCharacter('+', borderColor, fillerColor);

        // top and bottom lines
        for (int col = x + 1; col < x + width - 1; col++) {
            screen.setCharacter(col, y, horizontal);              // Top
            screen.setCharacter(col, y + height - 1, horizontal); // Bottom
        }

        // left and right lines
        for (int row = y + 1; row < y + height - 1; row++) {
            screen.setCharacter(x, row, vertical);               // Left
            screen.setCharacter(x + width - 1, row, vertical);   // Right
        }

        // draw corners
        screen.setCharacter(x, y, corner);                          // Top-Left
        screen.setCharacter(x + width - 1, y, corner);              // Top-Right
        screen.setCharacter(x, y + height - 1, corner);             // Bottom-Left
        screen.setCharacter(x + width - 1, y + height - 1, corner); // Bottom-Right
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }
}
