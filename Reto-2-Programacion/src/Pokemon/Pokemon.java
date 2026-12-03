package Pokemon;

import java.util.Scanner;

public class Pokemon {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println();
            System.out.println("1. Mostrar debilidades");
            System.out.println("2. Mostrar contra qué tipos es eficaz un ataque");
            System.out.println("3. Mostrar el daño de un ataque contra todos los tipos");
            System.out.println("4. Mostrar la eficacia de un ataque contra un oponente");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                // Debilidades de uno o dos tipos
                System.out.print("¿Cuántos tipos tiene el Pokémon (1 o 2)? ");
                int cantidad = sc.nextInt();
                int tipo1 = pedirTipo("Primer tipo: ");
                int tipo2 = -1;
                if (cantidad == 2) {
                    tipo2 = pedirTipo("Segundo tipo: ");
                }

                System.out.println("Debilidades:");
                for (int atacante = 0; atacante < Constantes.tiposPokemon.length; atacante++) {
                    double multiplicador = Constantes.efectividadesPokemon[atacante][tipo1];
                    if (cantidad == 2) {
                        multiplicador = multiplicador * Constantes.efectividadesPokemon[atacante][tipo2];
                    }
                    if (multiplicador > 1) {
                        System.out.println(Constantes.tiposPokemon[atacante] + " : x" + multiplicador);
                    }
                }

            } else if (opcion == 2) {
                // Tipos contra los que el ataque es muy eficaz
                int atacante = pedirTipo("Tipo del ataque: ");

                System.out.println("Es muy eficaz contra:");
                for (int defensor = 0; defensor < Constantes.tiposPokemon.length; defensor++) {
                    if (Constantes.efectividadesPokemon[atacante][defensor] == Constantes.EFICACIA_EME) {
                        System.out.println(Constantes.tiposPokemon[defensor]);
                    }
                }

            } else if (opcion == 3) {
                // Daño del ataque contra todos los tipos
                int atacante = pedirTipo("Tipo del ataque: ");

                for (int defensor = 0; defensor < Constantes.tiposPokemon.length; defensor++) {
                    double eficacia = Constantes.efectividadesPokemon[atacante][defensor];
                    System.out.println(Constantes.tiposPokemon[defensor] + " : " + mensaje(eficacia));
                }

            } else if (opcion == 4) {
                // Atacante contra oponente de uno o dos tipos
                int atacante = pedirTipo("Tipo del atacante: ");
                System.out.print("¿Cuántos tipos tiene el oponente (1 o 2)? ");
                int cantidad = sc.nextInt();
                int tipo1 = pedirTipo("Primer tipo del oponente: ");

                double eficacia = Constantes.efectividadesPokemon[atacante][tipo1];
                if (cantidad == 2) {
                    int tipo2 = pedirTipo("Segundo tipo del oponente: ");
                    eficacia = eficacia * Constantes.efectividadesPokemon[atacante][tipo2];
                }

                System.out.println(mensaje(eficacia));
            }

        } while (opcion != 5);

        sc.close();
    }

    // Pide un tipo hasta que exista y devuelve su posición en el vector
    public static int pedirTipo(String texto) {
        int posicion = -1;

        while (posicion == -1) {
            System.out.print(texto);
            String tipo = sc.next();

            for (int i = 0; i < Constantes.tiposPokemon.length; i++) {
                if (Constantes.tiposPokemon[i].equalsIgnoreCase(tipo)) {
                    posicion = i;
                }
            }

            if (posicion == -1) {
                System.out.println("Tipo no válido.");
            }
        }

        return posicion;
    }

    // Devuelve el mensaje que corresponde a la eficacia
    public static String mensaje(double eficacia) {
        if (eficacia == Constantes.EFICACIA_NA) {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_NA];
        } else if (eficacia == Constantes.EFICACIA_DNE) {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_DNE];
        } else if (eficacia == Constantes.EFICACIA_NME) {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_NME];
        } else if (eficacia == Constantes.EFICACIA_EME) {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_EME];
        } else if (eficacia == Constantes.EFICACIA_DE) {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_DE];
        } else {
            return Constantes.MENSAJES_EFICACIAS[Constantes.INDICE_NEUTRO];
        }
    }
}