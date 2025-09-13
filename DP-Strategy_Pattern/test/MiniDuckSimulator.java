package test;

import ducks.*;
import implementations.fly.FlyRocketPowered;
import implementations.quack.Squeak;

public class MiniDuckSimulator {
    public static void main(String[] args) {
        System.out.println("=== Duck Simulator - Strategy Pattern Demo ===\n");

        Duck mallard = new MallardDuck();
        mallard.performQuack();
        mallard.performFly();
        System.out.println();

        Duck rubber = new RubberDuck();
        rubber.performQuack();
        rubber.performFly();
        System.out.println();

        Duck decoy = new DecoyDuck();
        decoy.performQuack();
        decoy.performFly();
        System.out.println();

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
        System.out.println();

        System.out.println("=== Testing dynamic behavior changes ===");
        mallard.setQuackBehavior(new Squeak());
        mallard.performQuack();

        rubber.setFlyBehavior(new FlyRocketPowered());
        rubber.performFly();
    }
}