import ca.uqtr.annuaire.server.security.PassWordUtils;

public class TestPassWordUils {

    public static void main(String[] args) {

        String motDePasse = "AdminTest2026!";

        // Test 1 : Hachage du mot de passe
        String hash = PassWordUtils.hacherMotDePasse(motDePasse);

        System.out.println("===== HACHAGE =====");
        System.out.println("Hash : " + hash);

        // Test 2 : Mot de passe correct
        System.out.println("\n===== MOT DE PASSE CORRECT =====");

        boolean correct = PassWordUtils.verifierMotDePasse(
                motDePasse, hash
        );

        System.out.println("Résultat : " + correct);

        // Test 3 : Mot de passe incorrect
        System.out.println("\n===== MOT DE PASSE INCORRECT =====");

        boolean incorrect = PassWordUtils.verifierMotDePasse(
                "MauvaisMotDePasse", hash
        );

        System.out.println("Résultat : " + incorrect);

        // Test 4 : Vérification du sel aléatoire
        System.out.println("\n===== SEL ALEATOIRE =====");

        String hash2 = PassWordUtils.hacherMotDePasse(motDePasse);

        System.out.println("Hash 1 : " + hash);
        System.out.println("Hash 2 : " + hash2);

        System.out.println("Hashes différents : "
                + !hash.equals(hash2));
    }
}
