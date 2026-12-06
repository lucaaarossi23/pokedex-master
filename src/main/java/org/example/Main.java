package org.example;

import manager.Manager;

import java.lang.IO;

import static java.lang.IO.println;

public class Main {
    static void main() {
        Manager manager = new Manager();
        int option = 0;

        while (option != 4) {
            println("""
                    Scegli un'opzione:
                        1. Inserire un pokemon
                        2. Stampare la tabella
                        3. Rimuovere un pokemon
                        4. Esci
                    """);

            try {
                option = Integer.parseInt(IO.readln());
            } catch (NumberFormatException _) {
                println("Inserisci un numero valido.");
                continue;
            }

            switch (option) {
                case 1 -> manager.inserirePokemon();
                case 2 -> manager.stamparePokemon();
                case 3 -> manager.rimuoverePokemon();
                case 4 -> println("Ciao");
                default -> println("Scegli un numero da 1 a 4.");
            }
        }
    }
}
