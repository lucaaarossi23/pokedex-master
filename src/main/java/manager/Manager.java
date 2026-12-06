package manager;

import classes.Pokemon;
import database.Database;

import java.lang.IO;
import java.sql.SQLException;

import static java.lang.IO.println;

public class Manager {
    public Manager() {
        try {
            Database.getInstance();
        } catch (SQLException e) {
            println("Errore nella connessione al database: " + e.getMessage());
            System.exit(1);
        }
    }

    public static void inserirePokemon() {
        try {
            println("Inserisci ID:");
            int index = Integer.parseInt(IO.readln());
            println("Inserisci nome:");
            String name = IO.readln();
            println("Inserisci tipo 1:");
            String type1 = IO.readln();
            println("Inserisci tipo 2:");
            String type2 = IO.readln();
            println("Inserisci HP:");
            int hp = Integer.parseInt(IO.readln());
            println("Inserisci abilità:");
            String ability = IO.readln();

            Pokemon pokemon = new Pokemon(index, name, type1, type2, hp, ability);
            Database.getInstance().INSERT(pokemon);
            println("Pokemon inserito.");
        } catch (SQLException e) {
            println("Errore: " + e.getMessage());
        }
    }

    public static void stamparePokemon() {
        try {
            Database.getInstance().PRINT();
        } catch (SQLException e) {
            println("Errore: " + e.getMessage());
        }
    }

    public static void rimuoverePokemon() {
        try {
            println("Inserisci l'ID del pokemon da rimuovere:");
            int index = Integer.parseInt(IO.readln());
            Database.getInstance().REMOVE(index);
            println("Pokemon rimosso.");
        } catch (SQLException e) {
            println("Errore: " + e.getMessage());
        }
    }
}
