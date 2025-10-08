public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("MyZoo", "Tunis", 20);

        Animal lion = new Animal("Félidés", "Lion", 5, true);
        Animal tiger = new Animal("Félidés", "Tiger", 3, true);
        Animal elephant = new Animal("Éléphantidés", "Éléphant", 10, true);
        Animal lionDuplicate = new Animal("Félidés", "Lion", 4, true);

        System.out.println("Ajout Lion: " + myZoo.addAnimal(lion));
        System.out.println("Ajout Tiger: " + myZoo.addAnimal(tiger));
        System.out.println("Ajout Elephant: " + myZoo.addAnimal(elephant));
        System.out.println("Ajout Lion Duplicate: " + myZoo.addAnimal(lionDuplicate));


        for(int i = 0; i < 25; i++) {
            Animal a = new Animal("Animal" + i, "Nom" + i, i, false);
            if(!myZoo.addAnimal(a)) {
                System.out.println("Impossible d'ajouter " + a.getName() + " : zoo plein ou animal existant.");
            }
        }


        myZoo.displayAnimals();


        System.out.println("Index Lion: " + myZoo.searchAnimal(lion));
        System.out.println("Index Lion Duplicate: " + myZoo.searchAnimal(lionDuplicate));


        System.out.println("Suppression Lion: " + myZoo.removeAnimal(lion)); // true
        System.out.println("Suppression Lion à nouveau: " + myZoo.removeAnimal(lion)); // false


        myZoo.displayZoo();


        Zoo anotherZoo = new Zoo("Zoo2", "Sfax", 10);
        anotherZoo.addAnimal(new Animal("Félidés", "Panther", 2, true));

        Zoo zooAvecPlusAnimaux = Zoo.comparerZoo(myZoo, anotherZoo);
        System.out.println("Zoo avec le plus d'animaux: " + zooAvecPlusAnimaux.getName());
    }
}

