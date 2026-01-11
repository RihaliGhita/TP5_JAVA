package Ex2;

public class Personne {
	private String Nom;
	private int age;
	public Personne(String Nom, int age ) {
		this.Nom=Nom;
		this.age=age ;
	}
	public String getNom() {
		return Nom;
		
	}
	public int getAge() {
		return age;
	}
	@Override
	public String toString() {
		return "Nom:"+ Nom + " | Age:"+ age +"ans";
		
	}

}
