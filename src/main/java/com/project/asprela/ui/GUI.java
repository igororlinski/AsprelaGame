package com.project.asprela.ui;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.model.entities.Item;

import java.io.IOException;
import java.util.List;

public interface GUI {

    enum ACTION { UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, INVENTORY, INTERACT}

    ACTION getNextAction() throws IOException;

    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    int getWidth();
    int getHeight();

    void drawHero(int x, int y, char symbol, TextColor color);
    void drawEnemy(int x, int y, char symbol, TextColor color);
    void drawItem(int x, int y, char symbol, TextColor color);
    void drawNPC(int x, int y, char symbol, TextColor color);

    void drawWall(int x, int y);
    void drawFloor(int x, int y);
    void drawSpike(int x, int y);

    void drawMarker(int x, int y);
    void drawHearts(int maxHealth, int y, int count, TextColor color);
    void drawDeath();

    void drawInventory(List<Item> items);

    void drawCombatMashing(char targetKey, int pressCount, int requiredPresses, double remainingTime);
    void drawCombatResult(boolean critical, boolean success, int enemyMaxHP, int enemyHP, int heroHP, int damageDealt);
    void drawEnemyAttack(int damage, int heroHP);
    String readNextChar() throws IOException;

    void drawRectangle(int boxX, int boxY, int width, int height);
    void drawString(int x, int y, String text, TextColor fg, TextColor bg);

}
