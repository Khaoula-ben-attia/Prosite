package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private int nbrAnimals;
    public static final int NBR_CAGES = 25;

    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.nbrAnimals = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            this.name = "Default Zoo";
        }
    }

    public String getCity() {
        return city;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    public boolean isZooFull() {
        return nbrAnimals >= NBR_CAGES;
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Le zoo est plein, impossible d'ajouter : " + animal.getName());
            return false;
        }
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                System.out.println("L’animal existe déjà : " + animal.getName());
                return false;
            }
        }
        animals[nbrAnimals++] = animal;
        System.out.println("Animal ajouté : " + animal.getName());
        return true;
    }

    public void displayAnimals() {
        System.out.println("Animaux dans " + name + " :");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(" - " + animals[i]);
        }
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrAnimals=" + nbrAnimals +
                '}';
    }
}
