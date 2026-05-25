package ProjecteAEA2_DungeonQuest;

public class Monstre {
	// Atributs del monstre
	private String nom;           // Nom del monstre
	private int vida;             // Vida actual
	private int penalitzacio;     // Penalització que provoca al jugador
	private int vidaInicial;      // Vida inicial per si cal fer comparacions

	// Constructor: crea un monstre amb nom, vida i penalització
	public Monstre(String nom, int vida, int penalitzacio) {
		this.nom = nom;
		this.vida = vida;
		this.penalitzacio = penalitzacio;
		vidaInicial = vida;  // Es guarda la vida original
	}

	// Getter del nom
	public String getNom() { 
		return nom; 
	}

	// Setter del nom
	public void setNom(String nom) {
		this.nom = nom; 
	}

	// Getter de la vida actual
	public int getVida() { 
		return vida; 
	}

	// Setter de la vida actual
	public void setVida(int vida) { 
		this.vida = vida; 
	}

	// Retorna quant penalitza aquest monstre al jugador
	public int getPenalitzacio() {
		return penalitzacio; 
	}
	
	// Retorna la vida inicial (abans de rebre danys)
	public int getVidaInicial() {
		return vidaInicial;
	}

	// Aquest mètode fa que el monstre rebi dany
	public void rebreDany(int dany) {
	    if (vida > 0) {
	        this.vida -= dany; // Resta el dany rebut
	        if (this.vida < 0) {
	            this.vida = 0;  // Evita que tingui vida negativa
	        }
	        System.out.println(nom + " ha rebut " + dany + " de dany. Vida restant: " + this.vida);
	    } else {
	        // Si ja està derrotat, no rep més dany
	        System.out.println(nom + " ja està derrotat.");
	    }
	}

	// Mètode toString: mostra informació del monstre com a text
	@Override
	public String toString() {
		return nom  +
				" Vida: " + vida +  
				" Penalització: " + penalitzacio;
	}
}
