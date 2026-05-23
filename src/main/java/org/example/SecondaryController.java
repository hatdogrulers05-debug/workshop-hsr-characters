package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SecondaryController {

    @FXML private TableView<Character> characterTable;
    @FXML private TableColumn<Character, Integer> colId;
    @FXML private TableColumn<Character, String> colName;
    @FXML private TableColumn<Character, String> colPath;
    @FXML private TableColumn<Character, Integer> colLevel;

    private final ObservableList<Character> characterList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Tie TableView columns to our Character object methods
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPath.setCellValueFactory(new PropertyValueFactory<>("path"));
        colLevel.setCellValueFactory(new PropertyValueFactory<>("level"));

        loadCharactersFromSupabase();
    }

    private void loadCharactersFromSupabase() {
        String query = "SELECT id, name, path, level FROM characters ORDER BY level DESC, id ASC";

        try (Connection conn = DB.connect();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                characterList.add(new Character(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("path"),
                        rs.getInt("level")
                ));
            }

            // Render rows to screen
            characterTable.setItems(characterList);

        } catch (Exception e) {
            System.err.println("Database fetch error for characters table!");
            e.printStackTrace();
        }
    }
}
