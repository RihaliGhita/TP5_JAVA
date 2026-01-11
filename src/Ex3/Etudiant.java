package Ex3;

public class Etudiant {
	private String Nom;
	private double moyenne;
	public Etudiant(String nom, double moyenne) {
        this.Nom = nom;
        this.moyenne = moyenne;
    }

    public String getNom() {
        return Nom;
    }

    public double getMoyenne() {
        return moyenne;
    }
    public String getMention() {
        if (moyenne >= 16) return "Très Bien";
        if (moyenne >= 14) return "Bien";
        if (moyenne >= 12) return "Assez Bien";
        if (moyenne >= 10) return "Passable";
        return "Ajourné";
    }
    @Override
    public String toString() {
        return Nom + " : " + moyenne;
    }

}
