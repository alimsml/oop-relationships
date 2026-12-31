class Animal {
    String speak() {
        return "some sound";
    }
}

// Inheritance: Dog is a specialized kind of Animal.
class Dog extends Animal {
    @Override
    String speak() {
        return "woof";
    }
}

class Engine {
    void start() {
        System.out.println("Composition: Engine started");
    }
}

// Composition: Car creates and owns its Engine.
class Car {
    private final Engine engine = new Engine();

    void start() {
        engine.start();
    }
}

class Player {
    private final String name;

    Player(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

// Aggregation: Team receives independently existing Player objects.
class Team {
    private final String name;
    private final Player player;

    Team(String name, Player player) {
        this.name = name;
        this.player = player;
    }

    void showPlayer() {
        System.out.println("Aggregation: " + player.getName() + " plays for " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println("Inheritance: Buddy says " + dog.speak());

        Car car = new Car();
        car.start();

        Player ada = new Player("Ada");
        Team team = new Team("Blue Jays", ada);
        team.showPlayer();
    }
}
