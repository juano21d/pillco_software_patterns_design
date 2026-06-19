package com.patterns.strategy.videogame;

public class DefensiveBehavior implements EnemyBehavior {

    @Override
    public void execute(String enemyName) {
        System.out.println("[" + enemyName + "] Comportamiento DEFENSIVO: se retira y espera al jugador.");
    }

    @Override
    public String getBehaviorName() {
        return "Defensivo";
    }
}
