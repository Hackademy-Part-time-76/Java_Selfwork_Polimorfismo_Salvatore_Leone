public class App {
    public static void main(String[] args) throws Exception {
        new Restaurant("Ristoria Pizzorante", new Dish[]{
            new Dish("Pasta asciutta", 5),
            new Dish("Pizza Margherita", 6),
            new Dish("Lasagna", 10.50)
        }, new Drink[]{
            new Drink("Acqua Squarata", 1.99),
            new Drink("Quartino diVino", 4.50),
            new Drink("Birra Giannetti", 4.00)
        }).displayMenu();
    }
}
