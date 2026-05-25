package ProjecteAEA2_DungeonQuest;

import java.util.Random;

// Representa una sala dins la masmorra, que pot contenir monstres, trampes i tresors
public class Sala {

	private String nom;            // Nom identificador de la sala
	private String tipus;          // Tipus de sala: normal, sortida, pont, teranyina, congelada
	private Tresor tresor;        // Tresor que pot contenir la sala
	private Monstre monstre;      // Monstre que pot habitar la sala
	private char portes[];        // Direccions obertes (N, S, E, O)
	private boolean explorada;    // Indica si el jugador ja ha explorat la sala
	private Trampa trampa;        // Trampa que pot activar-se en entrar

	// Constructor per a sales inicials (sense monstres, trampes ni tresors, i ja explorades)
	public Sala(String nom, char portes[]) {
		this.nom = nom;
		this.tipus = "normal";
		this.tresor = null;
		this.monstre = null;
		this.trampa = null;
		this.portes = portes;
		this.explorada = true;
	}

	// Constructor específic per a la sala de sortida del joc (totes les portes obertes)
	public Sala(String nom) {
		this.nom = nom;
		this.tipus = "sortida";
		this.portes = new char[]{'N', 'O', 'S', 'E'};
		this.tresor = null;
		this.monstre = null;
		this.trampa = null;
		this.explorada = false;
	}

	// Constructor per a sales generades aleatòriament
	public Sala(String nom, char portes[], boolean aleatoria) {
		this.nom = nom;
		this.portes = portes;
		this.explorada = false;

		Random random = new Random();
		double numAleatori;

		// Assignació aleatòria del tipus de sala
		numAleatori = random.nextDouble();
		if (numAleatori < 0.65) {
			this.tipus = "normal";
		} else if (numAleatori < 0.80) {
			this.tipus = "pont";
		} else if (numAleatori < 0.90) {
			this.tipus = "teranyina";
		} else {
			this.tipus = "congelada";
		}

		// Possibilitat de tenir un tresor (30%)
		numAleatori = random.nextDouble();
		if (numAleatori < 0.3) {
			this.tresor = Masmorra.getTresorAleatori();
		} else {
			this.tresor = null;
		}

		// Possibilitat de tenir un monstre (45%)
		numAleatori = random.nextDouble();
		if (numAleatori < 0.45) {
			this.monstre = Masmorra.getMonstreAleatori();
		} else {
			this.monstre = null;
		}

		// Possibilitat de tenir una trampa (25%)
		numAleatori = random.nextDouble();
		if (numAleatori < 0.25) {
			this.trampa = Masmorra.getTrampaAleatoria();
		} else {
			this.trampa = null;
		}
	}

	// Mètodes per accedir i modificar les dades de la sala
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getTipus() {
		return tipus;
	}

	public Tresor getTresor() {
		return tresor;
	}

	public Monstre getMonstre() {
		return monstre;
	}

	public char[] getPortes() {
		return portes;
	}

	public boolean getExplorada() {
		return explorada;
	}

	// Marca la sala com a explorada
	public void setExplorada() {
		this.explorada = true;
	}

	public Trampa getTrampa() {
		return trampa;
	}

	// Comprova si la sala conté una trampa
	public boolean teTrampa() {
		return trampa != null;
	}

	// Elimina el tresor (per exemple, si el jugador el recull)
	public void eliminarTresor() {
		this.tresor = null;
	}

	// Retorna una descripció detallada de la sala
	@Override
	public String toString() {
		String text = "Sala: " + nom + "\n";
		text += "Tipus: " + tipus + "\n";

		if (monstre != null) {
			text += "Monstre: " + monstre + "\n";
		} else {
			text += "Monstre: cap\n";
		}

		if (tresor != null) {
			text += "Tresor: " + tresor + "\n";
		} else {
			text += "Tresor: cap\n";
		}

		if (trampa != null) {
			text += "Trampa: " + trampa.getNom() + "\n";
		} else {
			text += "Trampa: cap\n";
		}

		text += "Portes: ";
		for (int i = 0; i < portes.length; i++) {
			text += portes[i] + " ";
		}
		text += "\n";

		if (explorada) {
			text += "Explorada: Sí\n";
		} else {
			text += "Explorada: No\n";
		}

		return text;
	}
}
