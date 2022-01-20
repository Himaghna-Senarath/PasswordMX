package passwordmanagerx.ui.controllers;

import java.util.ArrayList;

import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.geometry.VPos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import org.json.JSONObject;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import passwordmanagerx.Data.Entries;
import passwordmanagerx.Data.ProcessEntry;
import passwordmanagerx.Main;
import passwordmanagerx.Paths;
import passwordmanagerx.ciphertools.AesKeyManager;

public class PasswordDashboard implements ILayoutController {

	private final EntryState entryState = new EntryState();
	private EntryControllerimpl entryController;
	private Stage dashboardStage = null;
	int gridItems = 0, maxItemsPerRow = 1;
		
	@Override
	public void init(Stage stage) {

		ArrayList<JSONObject> data = Entries.getAllEntries();
		dashboardStage = stage;
		
		stage.setOnHiding(event -> exitLayout());
		stage.setResizable(false);
		GridPane dashboard = new GridPane();
		StackPane header = new StackPane();
		header.setStyle("-fx-padding: 13 15 16 15;");
		header.setMinHeight(53);
		Button addentry = new Button(), exit = new Button();

		exit.setText("  Exit  ");
		exit.setOnMouseClicked(event -> exitLayout());
		addentry.setText("Add Entry");
		addentry.setOnMouseClicked(event -> {

			if (entryController == null) {
				entryController = new EntryControllerimpl();
				entryState.setEntryController(entryController);
				entryState.init(this, Main.loadEntry(entryController));
				entryState.populateData(new ProcessEntry());
			}
			entryState.setState(EntryState.Mode.CREATEMODE);
			entryState.show();
		});

		addentry.setStyle("-fx-padding: 7px;\r\n"
				+ "    -fx-background-color: #FFFFFF;\r\n"
				+ "    -fx-background-radius: 5px;\r\n"
				+ "    -fx-border-radius: 9px;\r\n"
				+ "    -fx-border-width: 0.2px;\r\n"
				+ "    -fx-border-color: black;");

		exit.setStyle("-fx-padding: 7px;\r\n"
				+ "    -fx-background-color: #FFFFFF;\r\n"
				+ "    -fx-background-radius: 9px;"
				+ "	   -fx-border-color: #FF0000;"
				+ "    -fx-text-fill: #FF0000;"
				+ "    -fx-border-radius: 9px;\r\n"
				+ "    -fx-border-width: 0.2px;\r\n"
				+ "    -fx-border-color: black;");

		try {
			ImageView imageView = new ImageView(Main.class.getResource("images/icons/add.png").toExternalForm());

			imageView.setFitHeight(16.5);
			imageView.setFitWidth(16.5);

			addentry.setGraphic(imageView);

		} catch (Exception e) {
			addentry.setText("+");
		}

		StackPane.setAlignment(addentry, Pos.CENTER_LEFT);
		StackPane.setAlignment(exit, Pos.CENTER_RIGHT);

		ArrayList<ProcessEntry> dataM = new ArrayList<>();

		for (JSONObject entry: data) {
			dataM.add(new ProcessEntry(entry));
		}
		gridItems = dataM.size();

		ScrollPane scrollview = new ScrollPane();
		GridPane grid = new GridPane();

		ColumnConstraints colConstraint = new ColumnConstraints(250);
		colConstraint.setHalignment(HPos.LEFT);

		RowConstraints rowConstraints = new RowConstraints(200);
		rowConstraints.setValignment(VPos.CENTER);

		grid.setStyle("-fx-padding: 0 0 0 0; -fx-border-radius: 5; -fx-background-radius: 10; -fx-border-color: #eeeeee; -fx-background-color: #eeeeee");
		grid.setHgap(3);
		grid.setVgap(5);

		int x = 0, y = 0;

		GridPane Aitempane = new GridPane();

		Label Aitemname = new Label("Name");
		Aitemname.setMinWidth(190);
		Aitemname.setTextAlignment(TextAlignment.CENTER);

		Label Aitemmd = new Label("Modified Date");

		Aitemmd.setMinWidth(90);
		Aitemname.setTextAlignment(TextAlignment.LEFT);

		Button Aedit = new Button();

		Aedit.setOnMouseClicked(event -> {

			if (entryController == null) {
				entryController = new EntryControllerimpl();
				entryState.setEntryController(entryController);
				entryState.init(this, Main.loadEntry(entryController));
			}
			entryState.populateData(new ProcessEntry());
			entryState.setState(EntryState.Mode.CREATEMODE);
			entryState.show();
		});

		Aitemname.setFont(Font.font("Segoe UI Semibold"));
		Aitemname.setPrefHeight(80);

		Aitemmd.setFont(Font.font("Segoe UI Semibold"));
		Aitemmd.setPrefHeight(23);

		Aitemname.setStyle("-fx-padding: 10 0 10 10;");
		Aitemmd.setStyle("-fx-padding: 10 0 10 10;");

		Aitempane.setStyle(""
				+ "-fx-padding: 0 8 0 8;"
				+ "-fx-border-radius: 5;"
				+ "-fx-background-radius: 5;"
				+ "-fx-background-color: #f6f6f6;"
				+ "    -fx-border-width: 0.2px;"
				+ "    -fx-border-color: black;"
		);


		Aitempane.setPrefHeight(33);
		Aitempane.setPrefWidth(350);

		Aedit.setStyle("-fx-padding: 7px;\r\n"
				+ "-fx-font-color: #7f7f7f;"
				+ "    -fx-background-color: #f6f6f6;\r\n"
				+ "    -fx-background-radius: 4px;\r\n"
				+ "    -fx-border-radius: 4px;\r\n"
				+ "    -fx-border-width: 0.2px;\r\n"
				+ "    -fx-border-color: #222222;");

		Aedit.setFont(Font.font("Segoe UI Semibold"));


		try {
			ImageView imageView = new ImageView(Main.class.getResource("images/icons/add.png").toExternalForm());
			imageView.setFitWidth(14.5);
			imageView.setFitHeight(14.5);
			Aedit.setGraphic(imageView);
			Aedit.setText("Add Entry");

		} catch (Exception e) {
		}

		Separator Asep = new Separator();
		Separator Asep1 = new Separator();

		Asep.setOrientation(Orientation.VERTICAL);
		Asep1.setOrientation(Orientation.VERTICAL);
		Asep1.setStyle("-fx-padding: 0 3 0 3;");
		Asep.setStyle("-fx-padding: 0 3 0 3;");

		GridPane.setConstraints(Aedit, 4, 0);
		GridPane.setConstraints(Aitemname, 0, 0);
		GridPane.setConstraints(Asep, 1, 0);
		GridPane.setConstraints(Asep1, 3, 0);
		GridPane.setConstraints(Aitemmd, 2, 0);

		Aitempane.getChildren().addAll(Aitemname, Aitemmd, Asep, Asep1, Aedit);

		GridPane.setConstraints(Aitempane, 0, 0);
		header.getChildren().add(Aitempane);

		y++;
		for (ProcessEntry entry : dataM) {

 			y++;

			GridPane itempane = new GridPane();

			Label itemname = new Label(entry.getTitle());
			itemname.setMinWidth(190);
			itemname.setTextAlignment(TextAlignment.CENTER);

			Label itemmd = new Label(entry.getModifiedDate().replace("/", ".").replace("\\", "."));

			itemmd.setMinWidth(90);
			itemname.setTextAlignment(TextAlignment.LEFT);

			Button edit = new Button(), delete = new Button();

			itemname.setFont(Font.font("Segoe UI"));
			itemname.setPrefHeight(80);

			itemmd.setFont(Font.font("Segoe UI"));
			itemmd.setPrefHeight(23);

			itemname.setStyle("-fx-padding: 10 0 10 10;");
			itemmd.setStyle("-fx-padding: 10 0 10 10;");

			itempane.setStyle(""
					+ "-fx-padding: 0 8 0 8;"
					+"-fx-background-color: white; "
					+ "-fx-border-radius: 5;"
					+ "-fx-background-radius: 5;"
					+ "-fx-background-color: white;"
					+ "    -fx-border-width: 0.2px;"
					+ "    -fx-border-color: black;"
			);

			itempane.setPrefHeight(33);
			itempane.setPrefWidth(350);

			edit.setStyle("-fx-padding: 7px;\r\n"
					+ "    -fx-background-color: #FFFFFF;\r\n"
					+ "    -fx-background-radius: 4px;\r\n"
					+ "    -fx-border-radius: 4px;\r\n"
					+ "    -fx-border-width: 0.2px;\r\n"
					+ "    -fx-border-color: #FFFFFF;");

			delete.setStyle("-fx-padding: 7px;\r\n"
					+ "    -fx-background-color: #FFFFFF;\r\n"
					+ "    -fx-background-radius: 4px;\r\n"
					+ "    -fx-border-radius: 4px;\r\n"
					+ "    -fx-border-width: 0.2px;\r\n"
					+ "    -fx-border-color: #FFFFFF;");

			try {
				ImageView imageView = new ImageView(Main.class.getResource("images/icons/edit.png").toExternalForm());
				imageView.setFitHeight(15.5);
				imageView.setFitWidth(15.5);
				edit.setGraphic(imageView);

				ImageView delete_img = new ImageView(Main.class.getResource("images/icons/delete.png").toExternalForm());
				delete_img.setFitHeight(13.5);
				delete_img.setFitWidth(13.5);
				delete.setGraphic(delete_img);
			} catch (Exception e) {
				edit.setText("Edit");
			}

			Separator sep = new Separator();
			Separator sep1 = new Separator();
			Separator sep2 = new Separator();

			sep.setOrientation(Orientation.VERTICAL);
			sep1.setOrientation(Orientation.VERTICAL);
			sep2.setStyle("-fx-padding: 0 3 0 3;");
			sep1.setStyle("-fx-padding: 0 3 0 3;");
			sep.setStyle("-fx-padding: 0 3 0 3;");

			sep2.setOrientation(Orientation.VERTICAL);

			GridPane.setConstraints(edit, 4, 0);
			GridPane.setConstraints(itemname, 0, 0);
			GridPane.setConstraints(sep, 1, 0);
			GridPane.setConstraints(sep1, 3, 0);
			GridPane.setConstraints(itemmd, 2, 0);
			GridPane.setConstraints(sep2, 5, 0);

			GridPane.setConstraints(delete, 6, 0);

			itempane.getChildren().addAll(itemname,sep2, delete, itemmd, sep, sep1, edit);

			itempane.setOnMouseClicked(event -> {
				if (entryController == null) {
					entryController = new EntryControllerimpl();
					entryState.setEntryController(entryController);
					entryState.init(this, Main.loadEntry(entryController));
				}
				entryState.setState(EntryState.Mode.READMODE);
				entryState.populateData(entry);
				entryState.show();

			});

			edit.setOnMouseClicked(event -> {
				if (entryController == null) {
					entryController = new EntryControllerimpl();
					entryState.setEntryController(entryController);
					entryState.init(this, Main.loadEntry(entryController));
				}
				entryState.setState(EntryState.Mode.EDITMODE);
				entryState.populateData(entry);
				entryState.show();
			});

			delete.setOnMouseClicked(event -> {
				Entries.deleteEntry(entry.getFileName());
				grid.getChildren().remove(itempane);
			});


			GridPane.setConstraints(itempane, 0, y);
			grid.getChildren().add(itempane);

		}

		scrollview.setStyle("-fx-padding: 10 8 10 15;");
		scrollview.setContent(grid);
		scrollview.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
		scrollview.setMinHeight(400);
		scrollview.setMinWidth(439.0);
		scrollview.getStyleClass().add(Paths.STYLESPATH.getPath() + "application.css");
		dashboard.add(header, 0, 0);
		dashboard.add(scrollview, 0, 1);

		Scene scene = new Scene(dashboard, dashboard.getPrefWidth(), header.getMinHeight() + scrollview.getMinHeight());

		dashboardStage.setScene(scene);
		dashboardStage.show();
	}
		
	public void refreshLayout() {
		init(dashboardStage);
	}

	@Override
	public void exitLayout() {
		AesKeyManager.setAesKey(null);
		if (dashboardStage != null) {
			dashboardStage.close();
		}
	}


}
