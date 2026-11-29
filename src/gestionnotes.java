import java.util.Scanner;
public class gestionnotes {
    public static void main(String[] args) {
        final double POIDS_DEVOIR = 0.4;
        final double POIDS_EXAMEN = 0.6;
        final int COEF_ALGO = 3;
        final int COEF_BD = 2;
        final int COEF_ANGLAIS = 1;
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
        System.out.print("Algorithmique, note de devoir : ");
        double devoirAlgo = scanner.nextDouble();
        System.out.print("Algorithmique, note d'examen : ");
        double examenAlgo = scanner.nextDouble();
        System.out.print("Base de données, note de devoir : ");
        double devoirBd = scanner.nextDouble();
        System.out.print("Base de données, note d'examen : ");
        double examenBd = scanner.nextDouble();
        System.out.print("Anglais, note de devoir : ");
        double devoirAnglais = scanner.nextDouble();
        System.out.print("Anglais, note d'examen : ");
        double examenAnglais = scanner.nextDouble();
        // ===== ÉTAPE 5 : CALCUL DES MOYENNES =====
        double moyenneAlgo = devoirAlgo * POIDS_DEVOIR + examenAlgo * POIDS_EXAMEN;
        double moyenneBd = devoirBd * POIDS_DEVOIR + examenBd * POIDS_EXAMEN;
        double moyenneAnglais = devoirAnglais * POIDS_DEVOIR + examenAnglais * POIDS_EXAMEN;
        // ===== ÉTAPE 6 : MOYENNE GÉNÉRALE =====
        int sommeCoefs = COEF_ALGO + COEF_BD + COEF_ANGLAIS;
        double moyenneGenerale = (moyenneAlgo * COEF_ALGO + moyenneBd * COEF_BD + moyenneAnglais * COEF_ANGLAIS) / sommeCoefs;
        // Ligne vide pour aérer
        System.out.println();

        // Affichage de l'identité (remis ici après les saisies)
        System.out.println("Étudiant : " + prenom + " " + nom + " (" + age + " ans)");
        System.out.println("Matricule : " + matricule);

        // Ligne de tirets
        System.out.println("--------------------------------");
        System.out.printf("Algorithmique     (coef %d) : %.2f%n", COEF_ALGO, moyenneAlgo);
        System.out.printf("Base de données   (coef %d) : %.2f%n", COEF_BD, moyenneBd);
        System.out.printf("Anglais           (coef %d) : %.2f%n", COEF_ANGLAIS, moyenneAnglais);

        // Ligne de tirets
        System.out.println("--------------------------------");
        // Moyenne générale
        System.out.printf("Moyenne générale : %.2f / 20%n", moyenneGenerale);
    }
}

