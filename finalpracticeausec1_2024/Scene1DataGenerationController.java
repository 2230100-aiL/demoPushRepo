package com.example.finalpracticeausec1_2024;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.management.monitor.Monitor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Scene1DataGenerationController {
    @javafx.fxml.FXML
    private ComboBox<Integer> diagonalComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> resolutionComboBox;
    @javafx.fxml.FXML
    private TableColumn<Monitor, Integer> diagCol;
    @javafx.fxml.FXML
    private TextField priceTextField;
    @javafx.fxml.FXML
    private TextField modelTextField;
    @javafx.fxml.FXML
    private Text textmessegeField;
    @javafx.fxml.FXML
    private TableView addMonitorTable;
    @javafx.fxml.FXML
    private TableColumn<Monitor, String> modelcol;
    @javafx.fxml.FXML
    private TableColumn<Monitor, String> resCol;
    @javafx.fxml.FXML
    private TableColumn<Monitor, Float> priceCol;

    @javafx.fxml.FXML
    public void initialize() {
        resolutionComboBox.getItems().addAll("HD", "HD+", "HD-Q", "FULL-HD");
        diagonalComboBox.getItems().addAll(17, 19, 22, 24);
        modelcol.setCellValueFactory(new PropertyValueFactory<>("model"));
        diagCol.setCellValueFactory(new PropertyValueFactory<>("diagonal"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        resCol.setCellValueFactory(new PropertyValueFactory<>("resolution"));

    }

    @javafx.fxml.FXML
    public void handleNextScene(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("scene2-data-processing.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();


    }

    @javafx.fxml.FXML
    public void handleAddMonitor(ActionEvent actionEvent) {
        if (modelTextField.getText().isEmpty()) {
            errortext.setText("enter model:");
            return;
        }
        if (resolutionComboBox.getValue() == null) {
            errortext.setText("enter resolution:");
            return;
        }
        if (diagonalComboBox.getValue() == null) {
            errorText.setText("enter Diagonal:");
            return;
        }
        if (priceTextField.getText().isEmpty()) {
            errorText.setText("enter price");
            return;
        }
        Monitor_2230100 monitor = new Monitor_2230100(
                modelTextField.getText(),
                resolutionComboBox.getValue(),
                diagonalComboBox.getValue(),
                Float.parseFloat(priceTextField.getText()),
                );
        addMonitorTable.getItems().add(monitor);
    }

    @javafx.fxml.FXML
    public void HandleSaveBin(ActionEvent actionEvent) {
        File file = new File("monitors.bin");
        try {
            boolean exist = file.exists();
            FileOutputStream fos = new FileOutputStream(file, true);
            ObjectOutputStream oos = exist ? new AppendableObjectOutputStream(fos) : new ObjectOutputStream(fos);
            for (Monitor m : addMonitorTable.getItems()) {
                oos.writeObject(m);
            }
            fos.close();
            oos.close();
        } catch (IOException e) {


        }
    }
}
