// BuilderDirector.java
import java.util.List;

public class BuilderDirector {

    private Builder builder;

    public BuilderDirector(Builder builder) {
        this.builder = builder;
    }

    // Solo obligatorios
    public Hamburger buildHamburger() {
        return builder.build();
    }

    // Con queso
    public Hamburger buildHamburgerWithCheese() {
        builder.buildCheese(true);
        return builder.build();
    }

    // Completa con todos los opcionales
    public Hamburger buildCompletHamburger(boolean cheese, List<String> ingredients) {
        builder.buildCheese(cheese);
        for (String ingredient : ingredients) {
            builder.buildAdditionalIngredients(ingredient);
        }
        return builder.build();
    }
}