package Ex5;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class TestFichiersStreams {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		Path chemin = Paths.get("C:\\Users\\PC\\eclipse-workspace\\TP5\\texte.txt");
        /* Lecture du fichier ligne par ligne */
		Stream<String> lignes = Files.lines(chemin);

        List<String> mots = lignes.flatMap(ligne -> Arrays.stream(ligne.split("\\s+"))).collect(Collectors.toList());

        /* Nombre total de mots */
        long nbMots = mots.size();
        System.out.println("Nombre de mots : " + nbMots);

        /* Mot le plus long */
        Optional<String> motPlusLong = mots.stream() .max(Comparator.comparingInt(String::length));
        motPlusLong.ifPresent(m ->System.out.println("Mot le plus long : " + m));

        /*Mots commençant par une voyelle */
        List<String> motsVoyelle = mots.stream().filter(m -> m.matches("(?i)^[aeiou].*")).collect(Collectors.toList());
        System.out.println("Mots commençant par une voyelle : " + motsVoyelle);

	}

}
