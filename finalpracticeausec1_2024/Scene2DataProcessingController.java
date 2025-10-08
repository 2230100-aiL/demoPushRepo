package com.example.finalpracticeausec1_2024;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.management.monitor.Monitor;
import java.io.*;

public class Scene2DataProcessingController
{
    @javafx.fxml.FXML
    private Text errorText;
    @javafx.fxml.FXML
    private TableColumn<Monitor,Integer> diagCol;
    @javafx.fxml.FXML
    private TableColumn<Monitor,Integer> PPICol;
    @javafx.fxml.FXML
    private TableColumn<Monitor,String> resCol;
    @javafx.fxml.FXML
    private TableColumn<Monitor,String> modelCol;
    @javafx.fxml.FXML
    private TableView<Monitor> MonitorTableView;
    @javafx.fxml.FXML
    private TableColumn<Monitor,Float> priceCol;

    @javafx.fxml.FXML
    public void initialize() {
        modelCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        resCol.setCellValueFactory(new PropertyValueFactory<>("resolution"));
        PPICol.setCellValueFactory(new PropertyValueFactory<>("PPI"));
        diagCol.setCellValueFactory(new PropertyValueFactory<>("Diagonal"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("Price"));
    }

    @javafx.fxml.FXML
    public void handleback(ActionEvent actionEvent) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("scene1-data-generation.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void handleLoadDataBin(ActionEvent actionEvent) {
        File file = new File("Monitors.bin");
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                try{
                    Monitor m = (Monitor) ois.readObject();
                    MonitorTableView.getItems().add(m);

                }catch(EOFException e){
                    break;
                }
            }catch(IOException | ClassNotFoundException e){

            }
        }

    }
}