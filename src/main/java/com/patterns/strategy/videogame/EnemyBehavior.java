package com.patterns.strategy.videogame;

/**
 * Patrón Strategy - Comportamiento de enemigos en videojuego
 * Permite cambiar el comportamiento en tiempo de ejecución sin modificar Enemy
 */
public interface EnemyBehavior {
    void execute(String enemyName);
    String getBehaviorName();
}
