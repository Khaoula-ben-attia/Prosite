public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;


    public Zoo() {
        animals = new Animal[25];
    }


    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
        this.animals = new Animal[25];
    }


    public Animal[] getAnimals() { return animals; }
    public void setAnimals(Animal[] animals) { this.animals = animals; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrCages() { return nbrCages; }
    public void setNbrCages(int nbrCages) { this.nbrCages = nbrCages; }

 
    public void displayZoo() {
        System.out.println("Zoo [Nom: " + name + ", Ville: " + city + ", Nombre de cages: " + nbrCages + "]");
        System.out.println("Animaux dans le zoo:");
        for (Animal a : animals) {
            if(a != null) a.displayAnimal();
        }
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                '}';
    }
}
