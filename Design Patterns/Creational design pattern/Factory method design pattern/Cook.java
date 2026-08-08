public abstract class Cook {
    public abstract Dish prepareReceipeForDish(String name);
    
    public void makeDish(String name) {
        Dish dish = prepareReceipeForDish(name);
        System.out.println("I am using, following ingredients."); 
        dish.ingredients();
        System.out.format("I prepared the dish %s, You may find the price below\n", dish.getClass().getSimpleName());
        dish.price();
    }
}