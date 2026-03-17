package com.project.asprela.userinput;

import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.model.map.Map;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class MoveCommandTest {
    private Hero hero;
    private Map map;
    private List<Entity> entities;
    private int dx;
    private int dy;

    @BeforeEach
    public void setup() {
        hero = Mockito.mock(Hero.class);
        map = Mockito.mock(Map.class);
        entities = new ArrayList<>();

        Mockito.when(hero.getX()).thenReturn(10);
        Mockito.when(hero.getY()).thenReturn(10);
    }

    @Test
    public void testExecuteMove() {
        MoveCommand command = new MoveCommand(hero, map, entities, 1, 0);

        Mockito.when(map.isPassable(11, 10)).thenReturn(false);

        command.execute();

        Mockito.verify(hero, Mockito.times(1)).setPosition(11, 10);
    }

    @Test
    public void testExecuteMoveBlocked() {
        MoveCommand command = new MoveCommand(hero, map, entities, 1, 0);

        Mockito.when(map.isPassable(11, 10)).thenReturn(true);

        command.execute();

        // Verify position was never updated
        Mockito.verify(hero, Mockito.never()).setPosition(Mockito.anyInt(), Mockito.anyInt());
    }

    @Test
    public void testExecuteMoveBlocked2() {
        MoveCommand command = new MoveCommand(hero, map, entities, 1, 0);

        Mockito.when(map.isPassable(11, 10)).thenReturn(false);

        Entity entity = Mockito.mock(Entity.class);
        Mockito.when(entity.getX()).thenReturn(11);
        Mockito.when(entity.getY()).thenReturn(10);
        entities.add(entity);

        command.execute();

        // Verify position was never updated
        Mockito.verify(hero, Mockito.never()).setPosition(Mockito.anyInt(), Mockito.anyInt());
    }

    @Test
    public void testExecuteMoveCollideNotWithHero() {
        MoveCommand command = new MoveCommand(hero, map, entities, 1, 0);

        Mockito.when(map.isPassable(11, 10)).thenReturn(false);
        entities.add(hero);

        command.execute();

        Mockito.verify(hero, Mockito.times(1)).setPosition(11, 10);
    }


}
