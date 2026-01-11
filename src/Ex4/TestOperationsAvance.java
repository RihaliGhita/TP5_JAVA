package Ex4;
import Ex3.Etudiant;
import java.util.*;
import java.util.stream.*;

public class TestOperationsAvance{
	public static void main(String[] args) {
	 List<Etudiant> etudiants = List.of(
	            new Etudiant("Ghita", 14.5),
	            new Etudiant("Yassine", 9.0),
	            new Etudiant("Amine", 12.75),
	            new Etudiant("Sara", 16.0),
	            new Etudiant("Omar", 8.5)
	        );
	 /*  Groupement par mention */
    Map<String, List<Etudiant>> parMention =etudiants.stream().collect(Collectors.groupingBy(Etudiant::getMention));
    System.out.println("Groupement par mention : " + parMention);
    
    /* Statistiques sur les moyennes */
    DoubleSummaryStatistics stats=etudiants.stream().mapToDouble(Etudiant::getMoyenne).summaryStatistics();
    System.out.println("Min : " + stats.getMin());
    System.out.println("Max : " + stats.getMax());
    System.out.println("Moyenne : " + stats.getAverage());


    /* flatMap – collections imbriquées */
    List<List<String>> groupes = List.of(
        List.of("Ghita", "Amine"),
        List.of("Sara", "Omar")
    );
    List<String> tousLesNoms =groupes.stream().flatMap(List::stream).collect(Collectors.toList());

        System.out.println("Tous les noms : " + tousLesNoms);
   }
}
