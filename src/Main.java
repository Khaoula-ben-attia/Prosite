public class Main {
    public static void main(String[] args) {
        Animal lion = new Animal("Félidés", "Lion", 5, true);

        Zoo myZoo = new Zoo("MyZoo", "Tunis", 20);

        myZoo.getAnimals()[0] = lion;

        myZoo.displayZoo();

        System.out.println(myZoo); // affiche l'objet Zoo, pas lisible directement
        System.out.println(lion);  // affiche l'objet Animal, pas lisible directement

        System.out.println("Via toString(): " + myZoo);
        System.out.println("Via toString(): " + lion);
    }
}
