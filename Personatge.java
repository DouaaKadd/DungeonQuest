package ProjecteAEA2_DungeonQuest;

import java.util.Random;

public class Personatge {
	private String nom; // Nom del personatge
	private int vida; // Vida del personatge
	private int atac; // Atac del personatge
	private int experiencia; // Experiència del personatge
	private int agilitat;// Agilitat del personatge
	private int forsa;// Força del personatge
	private int fil;//	 Fil del personatge
	private int col; // Columna del personatge
	private Tresor[] equipament; // Equipament del personatge (array de tresors)
	private int nombreTresors; // Nombre de tresors que porta
	private String causaMort; // Causa de la mort del personatge

	public Personatge(String nom) { // Constructor del personatge
		Random random = new Random(); 	// Generador de números aleatoris
		this.nom = nom; // Nom del personatge
		this.vida = random.nextInt(16) + 5; // Entre 5 i 20
		this.atac = random.nextInt(4) + 1;  // Entre 1 i 4
		this.experiencia = 0; // Inicialment 0
		this.agilitat = random.nextInt(8) + 4; // Entre 4 i 11
		this.forsa = random.nextInt(8) + 4;   // Entre 4 i 11
		this.fil = 0; // Inicialment a la fila 0
		this.col = 0; // Inicialment a la columna 0
		this.equipament = new Tresor[this.forsa]; // Mida igual a la força
		this.nombreTresors = 0; // Inicialment 0
		causaMort = ""; // Inicialment buit
	}
	// Getters i Setters
	public String getNom() {
		return nom;
	}

	public int getVida() {
		return vida;
	}

	public int getAtac() {
		return atac;
	}

	public int getExperiencia() {
		return experiencia;
	}

	public int getAgilitat() {
		return agilitat;
	}

	public int getForsa() {
		return forsa;
	}

	public int getFil() {
		return fil;
	}

	public int getCol() {
		return col;
	}
	
	public int[] getPosicio() { // Retorna la posició del personatge
	    return new int[]{
	    		fil, col
	    		};
	}
	
	public int getNombreTresors() {
		return nombreTresors;
	}
	
	public int getOr() { // Retorna el valor total dels tresors
        int totalOr = 0; // Inicialitzem el total a 0
        for (int i = 0; i < equipament.length; i++) { // Recorrem l'equipament
            if (equipament[i] != null) { // Si no és null
                totalOr += equipament[i].getValor(); // Afegim el valor del tresor al total
            }
        }
        return totalOr; // Retornem el total
    }

	public void setPosicio(int novaFil, int novaCol) { // Setters per la posició
	    this.fil = novaFil; // Actualitzem la fila
	    this.col = novaCol; // Actualitzem la columna
	}
	
	public String getCausaMort() { // Retorna la causa de la mort
		return causaMort;
	}

	public void setCausaMort(String causaMort) { // Setter per la causa de la mort
		this.causaMort = causaMort; // Inicialment buit
		switch(causaMort) { // Segons la causa de la mort
		case "pont": // Si és per pont
			this.causaMort = "Has mort per caiguda d’un pont"; 
			break;
		case "congelada": // Si és congelada
			this.causaMort = "Has mort congelat dins d'una sala de la masmorra";
			break;
		case "fugida": // Si és fugida
			this.causaMort = "Has mort intentant fugir d'un monstre";
			break;
		case "monstre": // Si és per monstre
			this.causaMort = "Has mort devorat/da per un monstre";
			break;
		case "trampa": //	 Si és per trampa
			this.causaMort = "Has mort per culpa d’una trampa mortal";
			break;
		}
		
	}

	public void realentitzar() { // Reduïm l'agilitat del personatge
		agilitat--; // Disminuïm l'agilitat
		System.out.println("L'agilitat ha disminuit!");
	}
	
	public void sumarExperiencia(int exp) { // Sumar experiència al personatge
		this.experiencia += exp; // Afegim l'experiència
		System.out.println("Experiència sumada correctament! + " + exp + " punts"); // Missatge de confirmació
	}

	public void atacar(Monstre m) { // Atacar un monstre
		m.rebreDany(atac); // El monstre rep dany 
		System.out.println(nom + " ha atacat el monstre amb " + atac + " punts de dany!"); 
	}

	public void explorar() {
		System.out.println(nom + " està explorant la sala en la posició: (" + fil + ", " + col + ")"); // Mostra la posició
	}
	
	public void moure(char direccio, Sala[][] mapa) { // recibe una dirección y el mapa de la massmorra para saber donde esta el personaje y como son las salas
	    Sala salaActual = mapa[fil][col]; //obtiene la sala actual donde esta el personaje
	    char[] portes = salaActual.getPortes(); //obtiene las puertas disponibles en la sala (N,S,E,O)
	    // declaramos booleans para saber si hay puertas en las direcciones (N,S,E,O) 
	    boolean nord = false;
	    boolean sud = false;
	    boolean est = false;
	    boolean oest = false;

	    if (portes.length > 0) { // Si hay puertas disponibles en la sala entra en el if
	        if (portes[0] == 'N')
	        { // compruebo si el array portes tiene N (nord)
	            nord = true; // boolean = true por lo tanto si que hay una puerta dirección norte
	        }
	        if (portes[1] == 'O')
	        { // compruebo si el array portes tiene O (oest)
	            oest = true; // boolean = true por lo tanto si que hay una puerta dirección oest
	        }
	        if (portes[2] == 'S')
	        { // compruebo si el array portes tiene S (sud)
	            sud = true; // boolean = true por lo tanto si que hay una puerta dirección sud
	        }
	        if (portes[3] == 'E') 
	        { // compruebo si el array portes tiene E (est)
	        	est = true; // boolean = true por lo tanto si que hay una puerta dirección est
	        }
	    }

	    if (direccio == 'N' && nord)  { // si la direccion elegida es N y hay una puerta en el N 
	        fil--; // resto 1 a la fila para que se mueva al norte
	        System.out.println(nom + " s'ha mogut cap al nord: (" + fil + ", " + col + ")");
	        if(!mapa[fil][col].getExplorada()) {
				System.out.println(nom + " explora la sala a (" + fil + ", " + col + ")");
				mapa[fil][col].setExplorada();
			}
	    } else if (direccio == 'S' && sud ) { // si la direccion elegida es S y hay una puerta en el S 
	        fil++; // sumo 1 a la fila para que se mueva al sud
	        System.out.println(nom + " s'ha mogut cap al sud: (" + fil + ", " + col + ")"); 
	        if(!mapa[fil][col].getExplorada()) {
				System.out.println(nom + " explora la sala a (" + fil + ", " + col + ")");
				mapa[fil][col].setExplorada();
			}
	    } else if (direccio == 'E' && est) { // si la direccion elegida es E y hay una puerta en el E 
	        col++; // sumo 1 a la columna para que se mueva al est
	        System.out.println(nom + " s'ha mogut cap a l'est: (" + fil + ", " + col + ")");
	        if(!mapa[fil][col].getExplorada()) {
				System.out.println(nom + " explora la sala a (" + fil + ", " + col + ")");
				mapa[fil][col].setExplorada();
			}
	    } else if (direccio == 'O' && oest) { // si la direccion elegida es O y hay una puerta en el O 
	        col--; // resto 1 a la columna para que se mueva al oest
	        System.out.println(nom + " s'ha mogut cap a l’oest: (" + fil + ", " + col + ")");
	        if(!mapa[fil][col].getExplorada()) {
				System.out.println(nom + " explora la sala a (" + fil + ", " + col + ")");
				mapa[fil][col].setExplorada();
			}
	    } else {
	        System.out.println("No es pot moure en aquesta direcció.");
	    }
	}


	public void afegirTresor(Tresor tresor) { // Afegir un tresor a l'equipament
		if (nombreTresors < forsa) { // Si hi ha espai a l'equipament
			equipament[nombreTresors++] = tresor; // Afegim el tresor
			System.out.println(nom + " ha afegit un tresor al seu equipament.");
		} else { // Si no hi ha espai
			System.out.println(nom + " no pot portar més tresors.");
		}
	}
	
	public void restarVida(int punts) { // Restar vida al personatge
	    vida -= punts; // Restem els punts de vida
	    if (vida < 0) { // Si la vida és negativa
	        vida = 0; // La vida es 0
	    }
	    System.out.println("Has perdut " + punts + " punts de vida. Vida actual: " + vida);
	}

	public void mostrarInformacio() { // Mostrar informació del personatge
		System.out.println("Nom: " + nom); // Nom del personatge
		System.out.println("Vida: " + vida); // Vida del personatge
		System.out.println("Atac: " + atac); // Atac del personatge
		System.out.println("Experiència: " + experiencia); // Experiència del personatge
		System.out.println("Agilitat: " + agilitat); // Agilitat del personatge
		System.out.println("Força: " + forsa); 	// Força del personatge
		System.out.println("Posició: (" + fil + ", " + col + ")"); // Posició del personatge
		System.out.print("Equipament: "); // Equipament del personatge
		if (nombreTresors == 0) { // Si no hi ha equipament
			System.out.println("Cap tresor"); // Missatge de cap tresor
		} else { // Si hi ha equipament
			for (int i = 0; i < nombreTresors; i++) { // Recorrem l'equipament
				System.out.print(equipament[i] + " ");	 // Mostrem els tresors
			}
			System.out.println();
		}
	}
}
