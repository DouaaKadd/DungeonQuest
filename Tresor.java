package ProjecteAEA2_DungeonQuest;

// Classe que representa un tresor dins el joc. Té un nom, un valor i un pes.
public class Tresor {

    private String nom;      // Nom del tresor (ex: "Collaret d’or")
    private int valor;       // Valor en monedes d’or
    private double pes;      // Pes del tresor

    // Constructor per crear un nou tresor
    public Tresor(String nom, int valor, double pes) {
        this.nom = nom;
        this.valor = valor;
        this.pes = pes;
    }

    // Retorna el nom del tresor
    public String getNom() {
        return nom;
    }

    // Permet canviar el nom del tresor
    public void setNom(String nom) {
        this.nom = nom;
    }

    // Retorna el valor del tresor
    public int getValor() {
        return valor;
    }

    // Permet canviar el valor del tresor
    public void setValor(int valor) {
        this.valor = valor;
    }

    // Retorna el pes del tresor
    public double getPes() {
        return pes;
    }

    // Permet canviar el pes del tresor
    public void setPes(double pes) {
        this.pes = pes;
    }

    // Retorna una descripció del tresor en format text
    @Override
    public String toString() {
        return nom + " (" + valor + " monedes d’or)";
    }
}
