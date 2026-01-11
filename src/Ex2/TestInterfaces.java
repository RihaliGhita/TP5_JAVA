package Ex2;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;


public class TestInterfaces {

	public static void main(String[] args) {
		List<Integer> nombres = Arrays.asList(3, 8, 12, 15, 20, 7, 25);
		// Nombres pairs
        Predicate<Integer> estPair = n -> n % 2 == 0;

        // Nombres supérieurs à 10
        
      Predicate<Integer> sup10 = n -> n > 10;
      List<Integer> pairs = nombres.stream().filter(estPair).collect(Collectors.toList());
     List<Integer> pairsSup10 = nombres.stream().filter(estPair.and(sup10)).collect(Collectors.toList());
     System.out.println("Nombres pairs : " + pairs);
     System.out.println("Nombres pairs > 10 : " + pairsSup10);
     
     List<String> mots = Arrays.asList("java", "python", "JavaScript", "C++");
     // Transformer en majuscules
     Function<String, String> enMajuscule = s -> s.toUpperCase();
     // Transformer en longueur
     Function<String, Integer> longueur = s -> s.length();

     List<String> motsMaj = mots.stream().map(enMajuscule).collect(Collectors.toList());
     List<Integer> tailles = mots.stream().map(longueur).collect(Collectors.toList());

     System.out.println("Mots en majuscules : " + motsMaj);
    System.out.println("Longueur des mots : " + tailles);

    List<Personne> personnes = new ArrayList<>();
    personnes.add(new Personne("Ghita", 20));
    personnes.add(new Personne("Wissal", 22));
    personnes.add(new Personne("Hajar", 25));

    // Trier par âge
     Comparator<Personne> parAge = (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge());

    // Trier par nom
      Comparator<Personne> parNom = (p1, p2) -> p1.getNom().compareTo(p2.getNom());

      personnes.sort(parAge);
      System.out.println("Tri par âge : " + personnes);
       personnes.sort(parNom);
      System.out.println("Tri par nom : " + personnes);
		

	}

}
