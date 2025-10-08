public class Zoo {
    private static final int MAX_ANIMALS = 25;
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = Math.min(nbrCages, MAX_ANIMALS); // On limite à MAX_ANIMALS
        this.animals = new Animal[MAX_ANIMALS];
        this.animalCount = 0;
    }
    public String getName() {
        return name;
    }

    public void displayZoo() {
        System.out.println("Zoo [Nom: " + name + ", Ville: " + city + ", Nombre de cages: " + nbrCages + "]");
        displayAnimals();
    }


    public boolean addAnimal(Animal animal) {
        if(animal == null || isZooFull() || searchAnimal(animal) != -1) {
            return false; // Zoo plein ou animal déjà présent
        }
        animals[animalCount++] = animal;
        return true;
    }


    public void displayAnimals() {
        if(animalCount == 0) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }
        System.out.println("Animaux dans le zoo:");
        for(int i = 0; i < animalCount; i++) {
            animals[i].displayAnimal();
        }
    }


    public int searchAnimal(Animal animal) {
        if(animal == null) return -1;
        for(int i = 0; i < animalCount; i++) {
            if(animals[i].getName().equalsIgnoreCase(animal.getName())) {
                return i;
            }
        }
        return -1; // Non trouvé
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if(index == -1) return false;

        for(int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[--animalCount] = null;
        return true;
    }


    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }


    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if(z1.animalCount >= z2.animalCount) return z1;
        else return z2;
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", animaux=" + animalCount +
                '}';
    }
}
