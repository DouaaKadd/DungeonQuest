package ProjecteAEA2_DungeonQuest;

import java.util.Random;

public class Masmorra {
    private static int M = 5; // Nombre de files de la masmorra
    private static int N = 5; // Nombre de columnes de la masmorra
    private static Sala[][] mapa; // Matriu que conté les sales de la masmorra
    private static Personatge personatge; // Objecte Personatge que representa el jugador
    private static Monstre[] monstres; // Llista de monstres que poden aparèixer a la masmorra
    private static Tresor[] tresors; // Llista de tresors que poden aparèixer a la masmorra
    private static Trampa[] trampes; // Llista de trampes que poden afectar al jugador

    // Constructor de la masmorra que inicialitza les dimensions i el personatge
    public Masmorra(int files, int columnes, Personatge p) {
        M = files; // Assignar el nombre de files
        N = columnes; // Assignar el nombre de columnes
        mapa = new Sala[M][N]; // Crear la matriu de sales amb les dimensions proporcionades

        // Inicialització de monstres amb les seves característiques (nom, vida, penalització)
        monstres = new Monstre[]{
            new Monstre("Goblin", 5, 1),
            new Monstre("Esquelet", 4, 1),
            new Monstre("Rata Gegant", 6, 0),
            new Monstre("Troll de les Cavernes", 12, 2),
            new Monstre("Guardià de Pedra", 15, 3),
            new Monstre("Mòmia Maleïda", 10, 2),
            new Monstre("Drac de la Masmorra", 25, 3)
        };
        
        // Inicialització de tresors amb les seves característiques (nom, valor, pes)
        tresors = new Tresor[]{
            new Tresor("Bossa d'or", 100, 0.5),
            new Tresor("Diamant blau", 500, 0.2),
            new Tresor("Idol antic", 1000, 2.0),
            new Tresor("Espasa encantada", 1500, 3.5)
        };
        
        // Inicialització de trampes amb les seves característiques (nom, dany, descripció)
        trampes = new Trampa[]{
            new Trampa("Fossa oculta", 10, "El personatge cau i rep dany"),
            new Trampa("Dards enverinats", 5, "El personatge és enverinat i perd vida progressivament"),
            new Trampa("Gas tòxic", 0, "El personatge inhala el gas i es torna més lent"),
            new Trampa("Portal maleït", 0, "El personatge és teletransportat a l'inici")
        };

        personatge = p; // Assignar el personatge

        // Inicialització de la masmorra (crear les sales)
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                // Condicions per a la creació de la primera sala (0,0) i les sales a les vores
                if (i == 0 && j == 0) {
                    mapa[i][j] = new Sala("Sala" + i + "-" + j, getPosicioMapaPortes(mapa, i, j));
                } else if ((i == 0 && j == mapa.length - 1) || (i == mapa[i].length - 1 && j == 0) || (i == mapa[i].length - 1 && j == mapa.length - 1)) { // Sales a les cantonades
                    mapa[i][j] = new Sala("Sala" + i + "-" + j); 
                } else {
                    mapa[i][j] = new Sala("Sala" + i + "-" + j, getPosicioMapaPortes(mapa, i, j), false); // Altres sales
                }
            }
        }
    }

    // Mètode per obtenir les portes disponibles per a una sala (N, O, S, E)
    private char[] getPosicioMapaPortes(Sala[][] mapa, int fila, int columna) {
        char[] portes = {'N', 'O', 'S', 'E'}; // Ordre de les portes: Nord, Oest, Sud, Est
        
        // \u0000 --> char null --> https://stackoverflow.com/questions/8534178/how-to-represent-empty-char-in-java-character-class

        // Condicions per eliminar les portes que no són possibles
        if (fila - 1 < 0) { // N (Porta Nord)
            portes[0] = '\u0000';
        }
        if (columna - 1 < 0) { // O (Porta Oest)
            portes[1] = '\u0000';
        }
        if (fila + 1 >= mapa.length) { // S (Porta Sud)
            portes[2] = '\u0000';
        }
        if (columna + 1 >= mapa[0].length) { // E (Porta Est)
            portes[3] = '\u0000';
        }

        return portes; // Retornar les portes disponibles
    }

    // Getter i setters per a la masmorra i el personatge
    public Sala[][] getMapa() {
        return mapa;
    }

    public void setMapa(Sala[][] mapa) {
        Masmorra.mapa = mapa;
    }

    public Personatge getPersonatge() {
        return personatge;
    }

    // Mètode per mostrar el mapa de la masmorra amb la posició del personatge
    public void mostrarMapa() {
        System.out.println("\nMapa de la masmorra:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                int[] pos = personatge.getPosicio(); // Obtenir la posició del personatge

                // Mostrar el mapa amb l'estat de les sales (explorada, no explorada, o la posició del personatge)
                if (pos[0] == i && pos[1] == j) {
                    System.out.print("& "); // Representar la posició del personatge amb un símbol
                } else if (mapa[i][j].getExplorada()) {
                    System.out.print("* "); // Sala explorada
                } else {
                    System.out.print("- "); // Sala no explorada
                }

            }
            System.out.println();
        }
    }

    // Mètode per comprovar si el joc ha acabat (el personatge ha mort)
    public boolean jocAcabat() {
        return personatge.getVida() <= 0;
    }

    // Mètode per obtenir un monstre aleatori
    public static Monstre getMonstreAleatori() {
        Random rand = new Random();
        return monstres[rand.nextInt(monstres.length)];
    }

    // Mètode per obtenir un tresor aleatori
    public static Tresor getTresorAleatori() {
        Random rand = new Random();
        return tresors[rand.nextInt(tresors.length)];
    }

    // Mètode per obtenir una trampa aleatoria
    public static Trampa getTrampaAleatoria() {
        Random rand = new Random();
        return trampes[rand.nextInt(trampes.length)];
    }
    
    // Mètode per calcular el percentatge de sales explorades
    public double getPercentatgeExplorat() {
        int contadorSales = 0;
        int contadorSalesExplorades = 0;

        // Comptar el nombre de sales explorades
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                if (mapa[i][j].getExplorada()) {
                    contadorSalesExplorades++; // Sala explorada
                }
                contadorSales++;
            }
        }

        // Calcular el percentatge de sales explorades
        double percentatge = ((double) contadorSalesExplorades / contadorSales) * 100;

        return percentatge; // Retornar el percentatge
    }
}
