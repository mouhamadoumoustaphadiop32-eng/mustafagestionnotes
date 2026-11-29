import java.util.Scanner;
public class gestionnotes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
                System.out.println("==================================");
                System.out.println(" RELEVÉ DE NOTES - L2");
                System.out.println("==================================");
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Âge : ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Matricule : ");
        String matricule = scanner.nextLine();
        System.out.println("Étudiant : " + prenom + " " + nom + " (" + age + " ans)");
        System.out.println("Matricule : " + matricule);
    }
}

