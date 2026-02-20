// ConcreteBuilder.java
import java.util.ArrayList;
import java.util.List;

public class ConcreteBuilder implements Builder {

    private String typeOfBread;
    private String typeOfMeat;
    private boolean cheese = false;
    private List<String> additionalIngredients = new ArrayList<>();

    public ConcreteBuilder(String typeOfBread, String typeOfMeat) {
        this.typeOfBread = typeOfBread;
        this.typeOfMeat = typeOfMeat;
    }

    @Override
    public void buildTypeOfBread(String typeOfBread) {
        this.typeOfBread = typeOfBread;
    }

    @Override
    public void buildTypeOfMeat(String typeOfMeat) {
        this.typeOfMeat = typeOfMeat;
    }

    @Override
    public void buildCheese(boolean cheese) {
        this.cheese = cheese;
    }

    @Override
    public void buildAdditionalIngredients(String ingredient) {
        this.additionalIngredients.add(ingredient);
    }

    public String getTypeOfBread() { return typeOfBread; }
    public String getTypeOfMeat() { return typeOfMeat; }
    public boolean isCheese() { return cheese; }
    public List<String> getAdditionalIngredients() { return additionalIngredients; }

    @Override
    public Hamburger build() {
        return new Hamburger(this);
    }
}