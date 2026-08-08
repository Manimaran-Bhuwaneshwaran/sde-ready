public class Chef extends Cook {
    public Dish prepareReceipeForDish(String dishName) {
        switch (dishName) {
            case "parota":
                return new Parota();
            case "briyani":
                return new Briyani();
            default:
                throw new IllegalArgumentException(dishName + " not available right now!");
        }
    }
}