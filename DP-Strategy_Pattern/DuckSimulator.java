// Strategy Pattern Implementation - Duck Simulator Example
// Based on Head First Design Patterns

// Behavior Interfaces
interface FlyBehavior {
    void fly();
}

interface QuackBehavior {
    void quack();
}

// Concrete Flying Behaviors
class FlyWithWings implements FlyBehavior {
    public void fly() {
        System.out.println("I'm flying!!");
    }
}

class FlyNoWay implements FlyBehavior {
    public void fly() {
        System.out.println("I can't fly");
    }
}

class FlyRocketPowered implements FlyBehavior {
    public void fly() {
        System.out.println("I'm flying with a rocket!");
    }
}

// Concrete Quacking Behaviors
class Quack implements QuackBehavior {
    public void quack() {
        System.out.println("Quack");
    }
}

class MuteQuack implements QuackBehavior {
    public void quack() {
        System.out.println("<< Silence >>");
    }
}

class Squeak implements QuackBehavior {
    public void quack() {
        System.out.println("Squeak");
    }
}

// Abstract Duck Class (Context)
abstract class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    public Duck() {
    }

    public abstract void display();

    public void performQuack() {
        quackBehavior.quack();
    }

    public void performFly() {
        flyBehavior.fly();
    }

    public void swim() {
        System.out.println("All ducks float, even decoys!");
    }

    public void setFlyBehavior(FlyBehavior fb) {
        flyBehavior = fb;
    }

    public void setQuackBehavior(QuackBehavior qb) {
        quackBehavior = qb;
    }
}

// Concrete Duck Classes
class MallardDuck extends Duck {
    public MallardDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    public void display() {
        System.out.println("I'm a real Mallard duck");
    }
}

class RedHeadDuck extends Duck {
    public RedHeadDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    public void display() {
        System.out.println("I'm a real Red Headed duck");
    }
}

class RubberDuck extends Duck {
    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Squeak();
    }

    public void display() {
        System.out.println("I'm a rubber duckie");
    }
}

class DecoyDuck extends Duck {
    public DecoyDuck() {
        setFlyBehavior(new FlyNoWay());
        setQuackBehavior(new MuteQuack());
    }

    public void display() {
        System.out.println("I'm a duck Decoy");
    }
}

class ModelDuck extends Duck {
    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    public void display() {
        System.out.println("I'm a model duck");
    }
}

// Test Class - Mini Duck Simulator
public class DuckSimulator {
    public static void main(String[] args) {
        System.out.println("=== Duck Simulator - Strategy Pattern Demo ===\n");

        // Test Mallard Duck
        System.out.println("Testing Mallard Duck:");
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();
        System.out.println();

        // Test Rubber Duck
        System.out.println("Testing Rubber Duck:");
        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performQuack();
        rubber.performFly();
        System.out.println();

        // Test Decoy Duck
        System.out.println("Testing Decoy Duck:");
        Duck decoy = new DecoyDuck();
        decoy.display();
        decoy.performQuack();
        decoy.performFly();
        System.out.println();

        // Test Dynamic Behavior Change
        System.out.println("Testing Dynamic Behavior Change:");
        Duck model = new ModelDuck();
        model.display();
        System.out.println("Before rocket power:");
        model.performFly();

        System.out.println("Adding rocket power:");
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
        System.out.println();

        // Test Behavior Reuse
        System.out.println("Testing Behavior Reuse:");
        System.out.println("Giving rubber duck rocket power:");
        rubber.setFlyBehavior(new FlyRocketPowered());
        rubber.performFly();

        System.out.println("Making mallard mute:");
        mallard.setQuackBehavior(new MuteQuack());
        mallard.performQuack();
    }
}