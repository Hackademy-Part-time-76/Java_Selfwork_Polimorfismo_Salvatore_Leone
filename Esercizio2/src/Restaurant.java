public class Restaurant {

    // imposto attributi privati per evitare che vengano modificati all'esterno della classe
    private String name;
    private Dish[] dishes;
    private Drink[] drinks;

    
    public Restaurant(String name, Dish[] dishes, Drink[] drinks) {
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }
    //non ho bisogno di getter e setter in quanto non voglio che vengano modificati dall'esterno della classe, quindi non li creo, stessa cosa per name che utilizzo all'interno della classe per stampare il menu.
    public void displayMenu() {
        System.out.println("Ecco il menu di " + name + ":");
        System.out.println("Dishes:");
        for (Dish dish : dishes) {
            System.out.println("- " + dish.getName() + ": €" + dish.getPrice());
        }

        //per ogni drinks stampo il nome e il prezzo, utilizzando i metodi getter della classe Drink stessa cosa che ho fatto per i dishes
        System.out.println("Drinks:");
        for (Drink drink : drinks) {
            System.out.println("- " + drink.getName() + ": €" + drink.getPrice());
        }
    }
}

