// Builder.java

public interface Builder {
    void buildTypeOfBread(String typeOfBread);
    void buildTypeOfMeat(String typeOfMeat);
    void buildCheese(boolean cheese);
    void buildAdditionalIngredients(String ingredient);
    Hamburger build();
}