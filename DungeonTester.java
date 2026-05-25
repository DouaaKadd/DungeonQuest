package ProjecteAEA2_DungeonQuest;

import java.util.Scanner;

public class DungeonTester {
    public static void main(String[] args) {
        // Crear un objecte Scanner per llegir les dades d'entrada de l'usuari
        Scanner teclat = new Scanner(System.in);
        
        // Demanar el nom del personatge a l'usuari
        System.out.print("Nom del teu personatge: ");
        String nom = teclat.nextLine();
        
        // Crear el personatge amb el nom introduït per l'usuari
        Personatge p = new Personatge(nom);
        
        // Crear una masmorra de 5x5 amb el personatge creat
        Masmorra masmorra = new Masmorra(5, 5, p);
        
        // Mostrar un missatge de benvinguda
        System.out.println("\nBenvingut/da a DungeonQuest, " + nom + "!");
        
        // Variables de control del joc
        boolean acabar = false;
        boolean escapar = false;
        
        // Bucle principal del joc, que continua mentre no s'acabi el joc ni el personatge mori o escapi
        while (!acabar && !masmorra.jocAcabat() && !escapar) {
            masmorra.mostrarMapa(); // Mostrar el mapa de la masmorra
            Sala sala = masmorra.getMapa()[p.getFil()][p.getCol()]; // Obtenir la sala actual del personatge
            System.out.println("\nInformació de la sala");
            System.out.println(sala); // Mostrar la informació de la sala actual
            
            // Activar trampa si hi ha alguna a la sala
            Trampa trampa = sala.getTrampa();
            if (trampa != null) {
                trampa.activar(p); // Activar la trampa
                if (p.getVida() == 0) { // Si el personatge mor per la trampa
                    p.setCausaMort("trampa");
                }
            }
            
            // Comprovar si el joc ha acabat per mort o si el personatge ha escapat
            if (masmorra.jocAcabat()) {
                System.out.println("\nHas mort! Fi de la partida.");
                System.out.println("Punts d'experiència aconseguits: " + p.getExperiencia());
                System.out.println("Causa de la mort: " + p.getCausaMort());
                System.out.println("Masmorra explorada un  " + masmorra.getPercentatgeExplorat() + "%");
            } else if (sala.getTipus().equals("sortida")) { // Si el personatge ha arribat a la sortida
                System.out.println("🏁 HAS ESCAPAT DE LA MASMORRA! 🏁");
                System.out.println(p.getNom() + " - " + p.getExperiencia() + " punts experiència - " + p.getVida() + " punts de vida:");
                System.out.println("   - Nombre de tresors: " + p.getNombreTresors() + " amb un total de " + p.getOr() + " monedes d'or");
                System.out.println("   - Masmorra explorada un  " + masmorra.getPercentatgeExplorat() + "%");
                escapar = true;
            } else { // Si encara no ha acabat el joc, mostrar les opcions
                System.out.println("\nQuè vols fer?");
                System.out.println("1. Moure");
                System.out.println("2. Explorar sala");
                System.out.println("3. Atacar monstre");
                System.out.println("4. Mostrar info del personatge");
                System.out.println("0. Sortir del joc");
                System.out.print("> ");

                int opcio = teclat.nextInt(); // Llegir l'opció de l'usuari
                teclat.nextLine(); // Netejar el buffer del scanner
                
                // Executar l'opció seleccionada
                switch (opcio) {
                    case 1: // Moure's a una altra sala
                        System.out.print("Direcció (N/S/E/O): ");
                        char d = teclat.nextLine().toUpperCase().charAt(0); // Llegir la direcció de moviment

                        System.out.println("Et trobes en una sala de tipus: " + sala.getTipus());
                        
                        boolean potSortir = true; // Variable per determinar si es pot sortir de la sala
                        
                        // Comprovar si la sala té trampes
                        if (sala.getTipus().equals("teranyina")) { // Sala amb teranyina
                            int tiradaForca = (int)(Math.random() * 12) + 1;
                            System.out.println("Tirada de força: " + tiradaForca);
                            if (tiradaForca <= p.getForsa()) {
                                System.out.println("Has superat la tirada de força i pots sortir.");
                            } else {
                                System.out.println("No has superat la tirada de força i et quedes a la sala.");
                                potSortir = false; // El jugador no pot moure's
                            }
                        } else if (sala.getTipus().equals("pont")) { // Sala amb pont
                            int tiradaAgilitat = (int)(Math.random() * 12) + 1;
                            System.out.println("Tirada d'agilitat: " + tiradaAgilitat);
                            if (tiradaAgilitat <= p.getAgilitat()) {
                                System.out.println("Has superat la tirada d'agilitat i pots sortir.");
                            } else {
                                System.out.println("No has superat la tirada d'agilitat: et quedes a la sala i perds 1 punt de vida.");
                                p.restarVida(1);
                                if (p.getVida() == 0) { // Si el personatge mor per el tipus de sala pont
                                    p.setCausaMort("pont"); 
                                }
                                potSortir = false; // El jugador no pot moure's
                            }
                        } else if (sala.getTipus().equals("congelada")) { // Sala congelada
                            int tiradaAgilitat = (int)(Math.random() * 12) + 1;
                            System.out.println("Tirada d'agilitat (sala congelada): " + tiradaAgilitat);
                            if (tiradaAgilitat <= p.getAgilitat()) {
                                System.out.println("Has mantingut l'equilibri i pots sortir.");
                            } else {
                                System.out.println("Rellisques! Et quedes a la sala i perds 2 punts de vida.");
                                p.restarVida(2);
                                if (p.getVida() == 0) { // Si el personatge mor per el tipus de sala congelada
                                    p.setCausaMort("congelada");
                                }
                                potSortir = false; // El jugador no pot moure's
                            }
                        }

                        // Comprovar si el jugador pot escapar d'un monstre
                        if (potSortir) {
                            Monstre monstre = sala.getMonstre();
                            if (monstre != null && monstre.getVida() > 0) {
                                int penalitzacio = monstre.getPenalitzacio();
                                System.out.println("Has fugit d’un monstre viu! Perds " + penalitzacio + " punts de vida.");
                                p.restarVida(penalitzacio);
                                if (p.getVida() == 0) { // Si el personatge mor per fugir d'un monstre
                                    p.setCausaMort("fugida");
                                }
                            }
                            
                            // Moure al personatge si té vida
                            if (p.getVida() > 0) {
                                p.moure(d, masmorra.getMapa()); // Moure el personatge
                            }
                        }
                        break;
                    
                    case 2: // Explorar sala
                        Tresor tresor = sala.getTresor();
                        if (tresor != null) {
                            p.afegirTresor(tresor); // Afegir el tresor al personatge
                            sala.eliminarTresor(); // Eliminar el tresor de la sala
                        } else {
                            System.out.println("No hi ha cap tresor a la sala!");
                        }
                        break;
                    
                    case 3: // Atacar monstre
                        Monstre m = sala.getMonstre();
                        if (m != null) {
                            if (m.getVida() > 0) {
                                p.atacar(m); // Atacar al monstre
                                if (m.getVida() == 0) {
                                    p.sumarExperiencia(m.getVidaInicial() * 2); // Sumant experiència per matar el monstre
                                }
                            } else {
                                System.out.println("El monstre ja està mort!");
                            }
                        } else {
                            System.out.println("No hi ha cap monstre a la sala!");
                        }
                        break;
                    
                    case 4: // Mostrar informació del personatge
                        p.mostrarInformacio();
                        break;
                    
                    case 0: // Sortir del joc
                        acabar = true;
                        break;

                    default:
                        System.out.println("Incorrecte, opció no vàlida.");
                }
                
                // Si el jugador no s'ha mogut, el monstre ataca
                if (opcio != 1) {
                    Monstre m = sala.getMonstre();
                    if (m != null && m.getVida() > 0) {
                        System.out.println(m.getNom() + " t’ataca!");
                        p.restarVida(1); // El monstre ataca i el jugador perd vida
                        if (p.getVida() == 0) { // Si el personatge mor per atac del monstre
                            p.setCausaMort("monstre");
                        }
                    }
                }
            }
        }
        
        // Mostrar informació final si el jugador ha mort o ha acabat el joc
        if (!p.getCausaMort().equals("Has mort per culpa d’una trampa mortal")) {
            if (masmorra.jocAcabat()) {
                System.out.println("\nHas mort! Fi de la partida.");
                System.out.println("Punts d'experiència aconseguits: " + p.getExperiencia());
                System.out.println("Causa de la mort: " + p.getCausaMort());
                System.out.println("Masmorra explorada un  " + masmorra.getPercentatgeExplorat() + "%");
            } else {
                if (acabar) {
                    System.out.println(" Has sortit del joc.");
                }
            }
        }
        
        teclat.close(); // Tancar l'escàner en finalitzar el joc
    }
}
