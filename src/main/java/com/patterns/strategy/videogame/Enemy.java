package com.patterns.strategy.videogame;

/**
 * Enemigo cuyo comportamiento puede cambiar en tiempo de ejecución (en partida).
 * Delega la acción a la estrategia actual sin conocer su implementación concreta.
 */
public class Enemy {

    private final String name;
    private EnemyBehavior behavior;

    public Enemy(String name, EnemyBehavior initialBehavior) {
        this.name = name;
        this.behavior = initialBehavior;
    }

    public void setBehavior(EnemyBehavior behavior) {
        System.out.println("  -> " + name + " cambia comportamiento a: " + behavior.getBehaviorName());
        this.behavior = behavior;
    }

    public void act() {
        behavior.execute(name);
    }
}
