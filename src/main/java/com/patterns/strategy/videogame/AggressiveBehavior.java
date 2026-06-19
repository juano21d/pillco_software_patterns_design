package com.patterns.strategy.videogame;

public class AggressiveBehavior implements EnemyBehavior {

    @Override
    public void execute(String enemyName) {
        System.out.println("[" + enemyName + "] Comportamiento AGRESIVO: ataca al jugador con máxima potencia.");
    }

    @Override
    public String getBehaviorName() {
        return "Agresivo";
    }
}
