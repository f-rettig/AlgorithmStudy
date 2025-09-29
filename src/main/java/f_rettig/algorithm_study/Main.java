/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class Main: The entry point for the application. Allows the user to select a benchmart .txt file
 * and displays the report.
 * @author Felicia Rettig
 * Date: April 4, 2025
 * Java 22
 */

package f_rettig.algorithm_study;

import f_rettig.algorithm_study.benchmark.BenchmarkReader;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;

import java.io.File;

public class Main extends Application {
	private TableView<BenchmarkReader.BenchmarkDataset> table = new TableView<>();
	private BenchmarkReader benchmarkReader = new BenchmarkReader();

	@Override
	public void start(Stage primaryStage) {
		Button openButton = new Button("Open Benchmark File");

		openButton.setOnAction(e -> {
			FileChooser fileChooser = new FileChooser();
			fileChooser.setTitle("Open Benchmark File");
			File file = fileChooser.showOpenDialog(primaryStage);

			if (file != null) {
				try {
					benchmarkReader.readFile(file);
					table.setItems(benchmarkReader.getDatasets());
				} catch (Exception ex) {
					ex.printStackTrace();
					showAlert("Error", "Could not read file: " + ex.getMessage());
				}
			}
		});

		// Label and assign Size column
		TableColumn<BenchmarkReader.BenchmarkDataset, Integer> sizeCol = new TableColumn<>("Size");
		sizeCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getSize()).asObject());

		// Label and assign Average Count column
		TableColumn<BenchmarkReader.BenchmarkDataset, String> avgCountCol = new TableColumn<>("Avg Count");
		avgCountCol.setCellValueFactory(data -> {
			double val = data.getValue().getAvgCount();
			return new javafx.beans.property.SimpleStringProperty(String.format("%.2f", val));
		});

		// Label and assign Coef Count column
		TableColumn<BenchmarkReader.BenchmarkDataset, String> countCoefCol = new TableColumn<>("Coef Count");
		countCoefCol.setCellValueFactory(data -> {
			double val = data.getValue().getCountCoef();
			return new javafx.beans.property.SimpleStringProperty(String.format("%.2f%%", val));
		});

		// Label and assign average time column.
		TableColumn<BenchmarkReader.BenchmarkDataset, String> avgTimeCol = new TableColumn<>("Avg Time");
		avgTimeCol.setCellValueFactory(data -> {
			double val = data.getValue().getAvgTime();
			return new javafx.beans.property.SimpleStringProperty(String.format("%.2f", val));
		});

		// Label and assign Coef Time column
		TableColumn<BenchmarkReader.BenchmarkDataset, String> timeCoefCol = new TableColumn<>("Coef Time");
		timeCoefCol.setCellValueFactory(data -> {
			double val = data.getValue().getTimeCoef();
			return new javafx.beans.property.SimpleStringProperty(String.format("%.2f%%", val));
		});

		table.getColumns().addAll(sizeCol, avgCountCol, countCoefCol, avgTimeCol, timeCoefCol);

		BorderPane root = new BorderPane();
		root.setTop(openButton);
		root.setCenter(table);

		Scene scene = new Scene(root, 405, 350);
		primaryStage.setTitle("Benchmark Report Viewer");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	private void showAlert(String title, String message) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setContentText(message);
		alert.showAndWait();
	}

	public static void main(String[] args) {
		launch(args);
	}
}