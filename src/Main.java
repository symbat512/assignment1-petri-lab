public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Symbat", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 70, 0.5));
        dish.add(new Microbe("Big", "Yeast", 20, 8.0));
        dish.add(new Microbe("Bob", "Yeast", 60, 2.0));
        dish.add(new Microbe("Anna", "E.coli", 50, 1.0));


        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + bad);


        for (int t = 1; t <= 8; t++) {
            if (t <= 3) {
                dish.feedAll(30);
            }
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }

        // 4. Итог
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}