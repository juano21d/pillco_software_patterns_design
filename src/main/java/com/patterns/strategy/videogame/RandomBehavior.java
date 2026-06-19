package com.patterns.strategy.videogame;

import java.util.Random;

public class RandomBehavior implements EnemyBehavior {

    private static final String[] ACTIONS = {
        "se mueve aleatoriamente por el mapa.",
        "ataca sin dirección definida.",
        "huye y luego regresa inesperadamente."
    };

    @Override
    public void execute(String enemyName) {
        String action = ACTIONS[new Random().nextInt(ACTIONS.length)];
        System.out.println("[" + enemyName + "] Comportamiento ALEATORIO: " + action);
    }

    @Override
    public String getBehaviorName() {
        return "Aleatorio";
    }
}
