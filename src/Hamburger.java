// Hamburger.java

import java.util.List;

public class Hamburger {

    private final String typeOfBread;
    private final String typeOfMeat;
    private final boolean cheese;
    private final List<String> additionalIngredients;

    public Hamburger(ConcreteBuilder builder) {
        this.typeOfBread = builder.getTypeOfBread();
        this.typeOfMeat = builder.getTypeOfMeat();
        this.cheese = builder.isCheese();
        this.additionalIngredients = builder.getAdditionalIngredients();
    }

    public String getTypeOfBread() {
        return typeOfBread;
    }

    public String getTypeOfMeat() {
        return typeOfMeat;
    }

    public boolean isCheese() {
        return cheese;
    }

    public List<String> getAdditionalIngredients() {
        return additionalIngredients;
    }

    @Override
    public String toString() {
        return "Hamburger [typeOfBread=" + typeOfBread +"\n"+ ", typeOfMeat=" + typeOfMeat+"\n"
                + ", cheese=" + cheese +"\n"+ ", additionalIngredients=" + additionalIngredients + "]";
    }
}
