package database;

import classes.Pokemon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static Database instance;
    private final Connection connection;

    private Database() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:pokemon.db");

        Statement statement = connection.createStatement();
        statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS pokemon (
                    `index` INTEGER PRIMARY KEY,
                    name TEXT,
                    type1 TEXT,
                    type2 TEXT,
                    hp INTEGER,
                    ability TEXT
                )
                """);
        statement.close();
    }

    public static Database getInstance() throws SQLException {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void INSERT(Pokemon p) throws SQLException {
        String query = "INSERT INTO pokemon (`index`, name, type1, type2, hp, ability) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, p.getIndex());
        statement.setString(2, p.getName());
        statement.setString(3, p.getType1());
        statement.setString(4, p.getType2());
        statement.setInt(5, p.getHp());
        statement.setString(6, p.getAbility());
        statement.executeUpdate();
        statement.close();
    }

    public void REMOVE(int index) throws SQLException {
        String query = "DELETE FROM pokemon WHERE `index` = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, index);
        statement.executeUpdate();
        statement.close();
    }

    public void PRINT() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet result = statement.executeQuery("SELECT * FROM pokemon");

        while (result.next()) {
            System.out.println("ID: " + result.getInt("index"));
            System.out.println("Nome: " + result.getString("name"));
            System.out.println("Tipo 1: " + result.getString("type1"));
            System.out.println("Tipo 2: " + result.getString("type2"));
            System.out.println("HP: " + result.getInt("hp"));
            System.out.println("Abilità: " + result.getString("ability"));
            System.out.println();
        }

        result.close();
        statement.close();
    }
}
