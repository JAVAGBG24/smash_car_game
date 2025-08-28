package org.example.core;

import org.example.entities.Player;
import org.example.entities.PlayerVehicle;

public class NewGame {
        // creating player and vehicle
        PlayerVehicle vehicle = new PlayerVehicle("Sedan", 5, 70, 4);
        Player player = new Player(100, vehicle);

        public void newGame() {

                player.setTag("Player");

                // creating and managing scene
                Scene scene = new Scene();
                scene.start(player);
        }
}
