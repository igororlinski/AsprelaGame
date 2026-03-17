package com.project.asprela.model.entities;

import com.project.asprela.model.map.Map;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class ExplorationTest {
    private Exploration exploration;
    private Map map;
    private Hero hero;
    private List<Entity> entities;

    @BeforeEach
    public void setup() {
        map = Mockito.mock(Map.class);

        hero = Mockito.mock(Hero.class);
        Mockito.when(hero.getX()).thenReturn(5);
        Mockito.when(hero.getY()).thenReturn(5);

        entities = new ArrayList<>();
        entities.add(hero);

        exploration = new Exploration(map, hero, entities);
    }

    @Test
    public void testReturnObjects(){
        assertEquals(map, exploration.getMap());
        assertEquals(hero, exploration.getHero());
        assertEquals(entities, exploration.getEntities());
    }

    @Test
    public void adjacentEntititesUpDown(){
        Entity up = Mockito.mock(Entity.class);
        Entity down = Mockito.mock(Entity.class);
        // hero is at 5, 5
        Mockito.when(up.getX()).thenReturn(5);
        Mockito.when(up.getY()).thenReturn(4);

        Mockito.when(down.getX()).thenReturn(5);
        Mockito.when(down.getY()).thenReturn(6);

        entities.add(up);
        entities.add(down);

        List<Entity> adjacent = exploration.getAdjacentInteractables();

        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(up));
        assertTrue(adjacent.contains(down));
    }

    @Test
    public void adjacentEntititesLeftRight(){
        Entity right = Mockito.mock(Entity.class);
        Entity left = Mockito.mock(Entity.class);
        // hero is at 5, 5
        Mockito.when(right.getX()).thenReturn(4);
        Mockito.when(right.getY()).thenReturn(5);

        Mockito.when(left.getX()).thenReturn(6);
        Mockito.when(left.getY()).thenReturn(5);

        entities.add(right);
        entities.add(left);

        List<Entity> adjacent = exploration.getAdjacentInteractables();

        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(right));
        assertTrue(adjacent.contains(left));
    }

    @Test
    public void adjacentEntititesNoDiagonal(){
        Entity diagonal1 = Mockito.mock(Entity.class);
        Entity diagonal2 = Mockito.mock(Entity.class);
        // hero is at 5, 5
        diagonal1.setPosition(4,4);
        diagonal2.setPosition(6,6);

        entities.add(diagonal1);
        entities.add(diagonal2);

        List<Entity> adjacent = exploration.getAdjacentInteractables();

        assertTrue(adjacent.isEmpty());
    }

    @Test
    public void adjacentEntititesNoDistanced() {
        // Hero is at (5, 5)
        Entity far = Mockito.mock(Entity.class);
        far.setPosition(14,14);

        entities.add(far);

        List<Entity> adjacent = exploration.getAdjacentInteractables();

        assertTrue(adjacent.isEmpty());
    }

    @Test
    public void adjacentNoHeroItself() {
        List<Entity> adjacent = exploration.getAdjacentInteractables();

        assertTrue(adjacent.isEmpty());
    }

}
