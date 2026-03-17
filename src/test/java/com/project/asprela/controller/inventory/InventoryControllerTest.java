package com.project.asprela.controller.inventory;

import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryControllerTest {
    private InventoryController controller;
    private GUI gui;

    @BeforeEach
    public void setup() {
        controller = new InventoryController();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    public void controllerStartsOpen() {
        // Should be false when first created
        assertFalse(controller.isExitRequested());
    }

    @Test
    public void closesOnQuit() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.QUIT);

        controller.update(gui);

        assertTrue(controller.isExitRequested());
    }

    @Test
    public void closesOnSelect() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.SELECT);

        controller.update(gui);

        assertTrue(controller.isExitRequested());
    }

    @Test
    public void closesOnInventory() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.INVENTORY);

        controller.update(gui);

        assertTrue(controller.isExitRequested());
    }

    @Test
    public void staysOpen() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.DOWN);

        controller.update(gui);

        assertFalse(controller.isExitRequested());
    }

    @Test
    public void staysOpenNone() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.NONE);

        controller.update(gui);

        assertFalse(controller.isExitRequested());
    }
}
