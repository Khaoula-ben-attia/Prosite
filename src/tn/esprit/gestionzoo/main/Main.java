/*package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("Esprit Zoo", "Tunis");

        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tigre = new Animal("Felidae", "Tigre", 3, true);
        Animal perroquet = new Animal("Psittacidae", "Perroquet", 2, false);

        myZoo.addAnimal(lion);
        myZoo.addAnimal(tigre);
        myZoo.addAnimal(perroquet);

        System.out.println(myZoo);

        myZoo.displayAnimals();

        myZoo.addAnimal(lion);

        System.out.println("Zoo plein ? " + myZoo.isZooFull());
    }
}
*/

package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("Esprit Zoo", "Tunis");

        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tigre = new Animal("Felidae", "Tigre", 3, true);
        Animal perroquet = new Animal("Psittacidae", "Perroquet", 2, false);

        myZoo.addAnimal(lion);
        myZoo.addAnimal(tigre);
        myZoo.addAnimal(perroquet);

        System.out.println(myZoo);
        myZoo.displayAnimals();
        myZoo.addAnimal(lion);

        System.out.println("Zoo plein ? " + myZoo.isZooFull());

        // === Prosit 5 ===
        System.out.println("\n=== Prosit 5 : Hiérarchie des animaux ===");

        Aquatic aquatic = new Aquatic("Fish", "Shark", 10, false, "Ocean");
        Terrestrial terrestrial = new Terrestrial("Feline", "Lion", 5, true, 4);
        Dolphin dolphin = new Dolphin("Mammal", "Flipper", 8, true, "Sea", 25.5f);
        Penguin penguin = new Penguin("Bird", "Pingu", 3, false, "Arctic", 50.0f);

        System.out.println(aquatic);
        System.out.println(terrestrial);
        System.out.println(dolphin);
        System.out.println(penguin);

        System.out.println("\n=== Test de la méthode swim() ===");
        aquatic.swim();
        dolphin.swim();
        penguin.swim();
    }
}
