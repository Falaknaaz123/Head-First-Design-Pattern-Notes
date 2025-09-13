package ducks;

import implementations.fly.FlyWithWings;
import implementations.quack.Quack;

public class RedHeadDuck extends Duck {
    public RedHeadDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    public void display() {
        System.out.println("I'm a real Red Headed duck");
    }
}