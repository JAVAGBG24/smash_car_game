package org.example.objects.powerUps;

public class PowerUpFactory {
    /**
     * Purpose: Should be a simple factory responsible for creating instances
     * of specific power-up classes based on an input key.
     */

    // TODO: implement DESIGN PATTERN: Factory Method Pattern It centralizes the object creation logic.
public static PowerUp createPowerUp(int key) {
    return switch (key) {
        case 0 -> new HealthKit();
        case 1 -> new Armor();
        default -> null;
    };
}
}
