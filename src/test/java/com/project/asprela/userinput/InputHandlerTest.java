package com.project.asprela.userinput;

import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.model.map.Map;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class InputHandlerTest {
    private InputHandler inputHandler;
    private Map map;
    private Hero hero;
    private List<Entity> entities;

    @BeforeEach
    public void setup() {
        map = Mockito.mock(Map.class);
        hero = Mockito.mock(Hero.class);
        entities = new ArrayList<>();
        inputHandler = new InputHandler(map, hero, entities);
    }

    @Test
    public void testHandleActionDirections(){
        Command commandUp = inputHandler.handleAction(GUI.ACTION.UP);
        assertNotNull(commandUp);
        assertInstanceOf(MoveCommand.class, commandUp);

        Command commandDown = inputHandler.handleAction(GUI.ACTION.DOWN);
        assertNotNull(commandDown);
        assertInstanceOf(MoveCommand.class, commandDown);

        Command commandLeft = inputHandler.handleAction(GUI.ACTION.LEFT);
        assertNotNull(commandLeft);
        assertInstanceOf(MoveCommand.class, commandLeft);

        Command commandRight = inputHandler.handleAction(GUI.ACTION.RIGHT);
        assertNotNull(commandRight);
        assertInstanceOf(MoveCommand.class, commandRight);
    }

    @Test
    public void testHandleActionDefaultNull(){
        assertNull(inputHandler.handleAction(GUI.ACTION.QUIT));
        assertNull(inputHandler.handleAction(GUI.ACTION.INTERACT));
        assertNull(inputHandler.handleAction(GUI.ACTION.INVENTORY));
        assertNull(inputHandler.handleAction(GUI.ACTION.NONE));
        assertNull(inputHandler.handleAction(GUI.ACTION.SELECT));
    }

    @Test
    public void testShoudlExit(){
        // initially false
        assertFalse(inputHandler.shouldExit());

        inputHandler.handleAction(GUI.ACTION.QUIT);
        assertTrue(inputHandler.shouldExit());

        //random
        inputHandler.handleAction(GUI.ACTION.UP);
        assertFalse(inputHandler.shouldExit());
    }

    @Test
    public void testShoudlInteract(){
        // initially false
        assertFalse(inputHandler.shouldInteract());

        inputHandler.handleAction(GUI.ACTION.INTERACT);
        assertTrue(inputHandler.shouldInteract());

        //random
        inputHandler.handleAction(GUI.ACTION.UP);
        assertFalse(inputHandler.shouldInteract());
    }

    @Test
    public void testShouldOpenInventory(){
        inputHandler.handleAction(GUI.ACTION.INVENTORY);
        assertTrue(inputHandler.shouldOpenInventory());

        inputHandler.handleAction(GUI.ACTION.QUIT);
        assertFalse(inputHandler.shouldOpenInventory());
    }
}
