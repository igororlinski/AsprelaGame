package com.project.asprela.model.entities_factory;

import com.project.asprela.model.entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LanternaEntityFactoryTest {
    private LanternaEntityFactory factory;
    private EntityData mockData;

    @BeforeEach
    public void setUp() {
        factory = new LanternaEntityFactory();
        mockData = Mockito.mock(EntityData.class);

        when(mockData.x()).thenReturn(10);
        when(mockData.y()).thenReturn(20);
        when(mockData.symbol()).thenReturn('@');
        when(mockData.color()).thenReturn(EntityColor.RED);
    }

    @Test
    public void createHeroCorrect() {
        Entity result = factory.create(EntityType.HERO, mockData);

        assertInstanceOf(Hero.class, result);
        Hero hero = (Hero) result;
        assertEquals(10, hero.getX());
        assertEquals(20, hero.getY());
        assertEquals('@', hero.getSymbol());
        assertEquals(EntityColor.RED, hero.getColor());
    }

    @Test
    public void createEnemyCorrect() {
        when(mockData.level()).thenReturn(5);
        Entity result = factory.create(EntityType.ENEMY, mockData);

        assertInstanceOf(Enemy.class, result);
        Enemy enemy = (Enemy) result;
        assertEquals(10, enemy.getX());
        assertEquals(20, enemy.getY());
        assertEquals('@', enemy.getSymbol());
        assertEquals(EntityColor.RED, enemy.getColor());
    }

    @Test
    public void createNpcCorrectSetData() {
        when(mockData.name()).thenReturn("Shopkeeper");
        when(mockData.dialogueLines()).thenReturn(List.of("Welcome!", "Buy something?"));

        Entity result = factory.create(EntityType.NPC, mockData);

        assertInstanceOf(NPC.class, result);
        NPC npc = (NPC) result;

        assertEquals("Shopkeeper", npc.getName());
        assertEquals(2, npc.getDialogue().getLength());
        assertEquals("Welcome!", npc.getDialogue().getLine(0));
    }

    @Test
    public void createNpcDefault(){
        when(mockData.name()).thenReturn(null);
        when(mockData.dialogueLines()).thenReturn(null);

        Entity result = factory.create(EntityType.NPC, mockData);

        assertInstanceOf(NPC.class, result);
        NPC npc = (NPC) result;

        assertEquals("Villager", npc.getName());
        assertNotNull(npc.getDialogue());
        assertEquals("...", npc.getDialogue().getLine(0));
    }

    @Test
    public void createItemCorrect() {
        when(mockData.name()).thenReturn("Magic Sword");

        Entity result = factory.create(EntityType.ITEM, mockData);

        assertInstanceOf(Item.class, result);
        Item item = (Item) result;
        assertEquals("Magic Sword", item.getName());
        assertEquals(10, item.getX());
    }
}
