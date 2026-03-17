package com.project.asprela.view.exploration.map;

import com.project.asprela.model.entities.Camera;
import com.project.asprela.model.map.Map;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.internal.verification.VerificationModeFactory.atLeastOnce;

class MapViewTest {

    private MapView mapView;
    private GUI gui;
    private Map map;
    private Camera camera;

    @BeforeEach
    void setup() {
        mapView = new MapView();
        gui = mock(GUI.class);

        when(gui.getWidth()).thenReturn(3);
        when(gui.getHeight()).thenReturn(3);

        map = new Map(1, 1);
        camera = new Camera(3, 3);
        camera.centerOn(0, 0, map.getWidth(), map.getHeight());
    }

    // Draws walls when hero views out of bounds
    @Test
    void drawsWallWhenOutOfBounds() {
        mapView.draw(map, gui, camera);

        verify(gui, atLeastOnce()).drawWall(anyInt(), anyInt());
    }

}
