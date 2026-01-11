package Ex3;
import java.util.*;
import java.util.stream.Collectors;

public class TestStream {
    public static void main(String[] args) {

        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Ghita", 14.5),
            new Etudiant("Yassine", 9.0),
            new Etudiant("Amine", 12.75),
            new Etudiant("Sara", 16.0),
            new Etudiant("Omar", 8.5)
        );
        List<Etudiant> admis = etudiants.stream().filter(e -> e.getMoyenne() > 10) .collect(Collectors.toList());
        System.out.println("Étudiants admis : " + admis);
       
        List<Etudiant> tries = admis.stream().sorted((e1, e2) -> Double.compare(e2.getMoyenne(), e1.getMoyenne()))
                                    .collect(Collectors.toList());

        System.out.println("Tri par moyenne décroissante : " + tries);


        /*  Extraire les noms en majuscules */
        List<String> nomsMajuscules = tries.stream().map(e -> e.getNom().toUpperCase()).collect(Collectors.toList());
        System.out.println("Noms en majuscules : " + nomsMajuscules);

        /*  Calculer la moyenne générale */
        double moyenneGenerale = etudiants.stream().mapToDouble(Etudiant::getMoyenne).average().orElse(0);
        System.out.println("Moyenne générale : " + moyenneGenerale);
    }
}
