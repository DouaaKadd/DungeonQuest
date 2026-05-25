package ProjecteAEA2_DungeonQuest;

// Classe que representa una trampa que pot aparèixer al joc
public class Trampa {

    private String nom;             // Nom de la trampa (ex: "Fossa oculta")
    private int dany;               // Dany que causa la trampa
    private String descripcio;     // Descripció de què fa la trampa

    // Constructor per crear una nova trampa
    public Trampa(String nom, int dany, String descripcio) {
        this.nom = nom;
        this.dany = dany;
        this.descripcio = descripcio;
    }

    // Retorna el nom de la trampa
    public String getNom() {
        return nom;
    }

    // Retorna el dany que causa la trampa
    public int getDany() {
        return dany;
    }

    // Retorna la descripció de la trampa
    public String getDescripcio() {
        return descripcio;
    }

    // Activa la trampa sobre un personatge concret
    public void activar(Personatge p) {
        System.out.println("Trampa activada: " + nom);
        System.out.println("	- " + descripcio);

        switch (nom) {
            case "Fossa oculta":
                // Resta vida directament
                p.restarVida(dany);
                break;

            case "Dards enverinats":
                // Resta una quantitat fixa de vida pel verí
                System.out.println("El verí fa efecte!");
                p.restarVida(3);
                break;

            case "Roca gegant":
                // El personatge ha d'intentar esquivar la roca amb una tirada d'agilitat
                int tirada = (int)(Math.random() * 12) + 1;
                System.out.println("Tirada d'agilitat per esquivar la roca: " + tirada);
                if (tirada > p.getAgilitat()) {
                    System.out.println("No l’has esquivat! Reps " + dany + " de dany.");
                    p.restarVida(dany);
                } else {
                    System.out.println("Has esquivat la roca a temps!");
                }
                break;

            case "Gas tòxic":
                // Ralentitza el personatge
                System.out.println("Et tornes més lent per culpa del gas tòxic...");
                p.realentitzar();
                break;

            case "Portal maleït":
                // Teletransporta el personatge a la posició inicial
                System.out.println("Has estat teletransportat a l’inici!");
                p.setPosicio(0, 0);
                break;
        }
    }

    // Retorna la trampa com a text descriptiu
    @Override
    public String toString() {
        return nom + " (Dany: " + dany + ") - " + descripcio;
    }
}
