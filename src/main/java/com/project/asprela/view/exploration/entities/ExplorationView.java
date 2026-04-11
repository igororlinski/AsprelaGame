    package com.project.asprela.view.exploration.entities;

    import com.project.asprela.model.entities.*;
    import com.project.asprela.ui.GUI;
    import com.project.asprela.view.exploration.effects_and_fragments.HPState;
    import com.project.asprela.view.exploration.effects_and_fragments.HPView;
    import com.project.asprela.view.exploration.effects_and_fragments.InteractionMarkerView;
    import com.project.asprela.view.exploration.map.MapView;
    import com.project.asprela.view.exploration.effects_and_fragments.NotificationView;
    import java.io.IOException;

    public class ExplorationView {

        private final Exploration model;

        private final HeroView heroView = new HeroView();
        private final EnemyView enemyView = new EnemyView();
        private final ItemView itemView = new ItemView();
        private final NPCView npcView = new NPCView();
        private final MapView mapView = new MapView();
        private final InteractionMarkerView markerView = new InteractionMarkerView();
        private final NotificationView notificationView;
        private final Camera camera;

        public ExplorationView(Exploration model, GUI gui) {
            this.model = model;
            this.camera = new Camera(gui.getWidth(), gui.getHeight());
            this.notificationView = new NotificationView(gui);
        }

        public void draw(GUI gui) throws IOException {
            gui.clear();

            camera.centerOn(model.getHero().getX(), model.getHero().getY(), model.getMap().getWidth(), model.getMap().getHeight());

            mapView.draw(model.getMap(), gui, camera);

            for (Entity e : model.getEntities()) {
                if (!camera.isVisible(e.getX(), e.getY())) continue;

                int x = camera.toScreenX(e.getX());
                int y = camera.toScreenY(e.getY());

                if (e instanceof Hero h) heroView.draw(x, y, h, gui);
                else if (e instanceof Enemy en) enemyView.draw(x, y, en, gui);
                else if (e instanceof Item i) itemView.draw(x, y, i, gui);
                else if (e instanceof NPC n) npcView.draw(x, y, n, gui);
            }

            drawInteractionMarkers(gui);

            gui.drawHearts(model.getHero().getMaxHealth(), 0, model.getHero().getHealth(), model.getHero().getHpState().getHeartColor());

            notificationView.checkIfNotificationActive();

            gui.refresh();
        }

        private void drawInteractionMarkers(GUI gui) {
            int hx = model.getHero().getX();
            int hy = model.getHero().getY();

            for (Entity e : model.getAdjacentInteractables()) {
                int wx = e.getX();
                int wy = e.getY() - 1;

                if (wx == hx && wy == hy) {
                    wy -= 1;
                }
                else if (!camera.isVisible(wx, wy)) {
                    continue;
                }

                markerView.drawMarker(camera.toScreenX(wx), camera.toScreenY(wy), gui);
            }
        }

        public NotificationView getNotificationView() {
            return notificationView;
        }
    }
