import java.util.Scanner;

public class ZooManagement {

    private int nbrCages = 20;
    private String zooName = "my zoo";


    public ZooManagement() {}


    public void saisirInfos() {
        Scanner sc = new Scanner(System.in);


        System.out.print("Entrez le nom du zoo : ");
        String name = sc.nextLine();
        while (name.trim().isEmpty()) {
            System.out.print("Nom invalide ! Entrez de nouveau : ");
            name = sc.nextLine();
        }
        this.zooName = name;


        System.out.print("Entrez le nombre de cages : ");
        int cages = -1;
        while (cages <= 0) {
            if (sc.hasNextInt()) {
                cages = sc.nextInt();
                if (cages <= 0) {
                    System.out.print("Le nombre doit être positif ! Essayez encore : ");
                }
            } else {
                System.out.print("Valeur invalide ! Entrez un entier positif : ");
                sc.next();
            }
        }
        this.nbrCages = cages;
    }


    public void afficherInfos() {
        System.out.println(zooName + " comporte " + nbrCages + " cages");
    }
}
