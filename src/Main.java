// Main.java
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Simple Hamburger
        ConcreteBuilder builder1 = new ConcreteBuilder("integral", "beef");
        BuilderDirector director1 = new BuilderDirector(builder1);
        Hamburger h1 = director1.buildHamburger();
        System.out.println(h1.toString());

        // Cheese Hamburger
        ConcreteBuilder builder2 = new ConcreteBuilder("white bread", "chicken");
        BuilderDirector director2 = new BuilderDirector(builder2);
        Hamburger h2 = director2.buildHamburgerWithCheese();
        System.out.println(h2.toString());

        // Complete Hamburger 
        ConcreteBuilder builder3 = new ConcreteBuilder("whitout gluten", "pork meat");
        BuilderDirector director3 = new BuilderDirector(builder3);
        Hamburger h3 = director3.buildCompletHamburger(true, List.of("lettuce", "tomato", "onion"));
        System.out.println(h3.toString());
    }
}