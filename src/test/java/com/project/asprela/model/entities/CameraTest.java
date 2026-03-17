package com.project.asprela.model.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CameraTest {
    private Camera camera;
    private final int viewportW = 20;
    private final int viewportH = 10;

    private final int worldW = 100;
    private final int worldH = 100;

    @BeforeEach
    public void setup() {
        camera = new Camera(viewportW, viewportH);
    }

    @Test
    public void cameraCenterOn(){
        camera.centerOn(50, 50, worldW, worldH);
        assertEquals(40, camera.getCamX());
        assertEquals(45, camera.getCamY());
    }

    @Test
    public void cameraClampsToTopLeftBoundaries(){
        // Target is very close to (0,0), which is (2,2)
        // Calculating center normally would give negative coordinates (2 - 10 = -8)
        // But clamp logic should force it to 0
        camera.centerOn(2, 2, worldW, worldH);

        assertEquals(0, camera.getCamX());
        assertEquals(0, camera.getCamY());
    }

    @Test
    public void cameraClampsToBottomRightBoundaries(){
        camera.centerOn(100, 100, worldW, worldH);

        assertEquals(80, camera.getCamX());
        assertEquals(90, camera.getCamY());
    }

    @Test
    public void toScreenCoordinates(){
        camera.centerOn(50, 50, worldW, worldH); // this sets up camera at 40,45

        assertEquals(0, camera.toScreenX(40));
        assertEquals(0, camera.toScreenY(45));

        assertEquals(10, camera.toScreenX(50));
        assertEquals(5, camera.toScreenY(50));
    }

    @Test
    public void isVisible(){
        camera.centerOn(50, 50, worldW, worldH); // x 40-60, y 45-55

        assertTrue(camera.isVisible(40,45));
        assertTrue(camera.isVisible(50,50));
        assertTrue(camera.isVisible(59,54));
    }

    @Test
    public void isVisibleFalse(){
        camera.centerOn(50, 50, worldW, worldH); // x 40-60, y 45-55

        assertFalse(camera.isVisible(39,50));
        assertFalse(camera.isVisible(60,50));
        assertFalse(camera.isVisible(50,44));
        assertFalse(camera.isVisible(50,55));
    }

}
