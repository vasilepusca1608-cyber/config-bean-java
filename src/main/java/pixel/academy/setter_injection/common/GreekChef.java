package pixel.academy.setter_injection.common;

public class GreekChef implements Chef {

    //constructor
    public GreekChef() {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }
    @Override
    public String getDailyRecipe() {
        return "Greek Salat - A fresh and healthy mix of tomatoes";
    }
}
