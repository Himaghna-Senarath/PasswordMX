package passwordmanagerx.ui.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import passwordmanagerx.Data.Entries;
import passwordmanagerx.Data.ProcessEntry;
import passwordmanagerx.Main;
import passwordmanagerx.ciphertools.AesKeyManager;
import passwordmanagerx.ciphertools.Encryption;
import passwordmanagerx.utils.DateUtils;
import passwordmanagerx.utils.StringUtils;

import java.awt.datatransfer.Clipboard;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class EntryControllerimpl implements Initializable, EntryController {

	@FXML protected Pane pane;
	@FXML protected Button L, R, AE;
	@FXML protected Pane entrypane;
	@FXML protected TextField name, url;
	@FXML protected ScrollPane scr;
	GridPane EntryGrid = new GridPane();

	protected Stage window;
	protected PasswordDashboard context = null;

	int keyColumn = 0;
	int valueColumn = 1;

	int MaxEntryFields = 30;
	boolean newEntry = false;
	String currentEntryFileName = "";
	ArrayList<Button> deleteBtns = new ArrayList<>();

	@Override
	public void exitLayout() {
		if (window != null) {
			window.close();
		}
	}

	@Override
	public void show(){
		if (window != null){
			window.show();
		}
	}

	@Override
	public void init(Stage stage) {
		this.window = stage;

		entrypane.getChildren().add(EntryGrid);
		scr.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
		scr.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

		stage.setResizable(false);
		pane.requestFocus();
		configButtons();

		newEntryField(3);
		populateEntryFields(new ProcessEntry());
	}

	public void deleteEntryFieldsBottomTop(int upto) {
		ArrayList<Node> nodes = new ArrayList<>(EntryGrid.getChildren());
		for (Node node: nodes) {
			int row = GridPane.getRowIndex(node);

			if (row >= upto) {
				EntryGrid.getChildren().remove(node);
			}
		}
	}

	@Override
	public void populateEntryFields(ProcessEntry data) {
		int KeyColumn = 0, ValueColumn = 1, CopyButtonColumn = 2;

		this.currentEntryFileName = data.getFileName();
		this.name.setText(data.getTitle());
		this.url.setText(data.getURL());

		ArrayList<String[]> entries = data.getEntries();

		int totalEntries = EntryGrid.getRowCount();

		if (totalEntries < entries.size()) {
			newEntryField(entries.size() - totalEntries);
		}
		else if (totalEntries > entries.size()) {
			deleteEntryFieldsBottomTop(totalEntries - (totalEntries - entries.size()));
		}

		for (Node node : EntryGrid.getChildren()) {

			int column = GridPane.getColumnIndex(node);
			int row = GridPane.getRowIndex(node);

			if (column == KeyColumn || column == ValueColumn) {

				((TextField) node).setText(entries.get(row)[column]);

			} else if (column == CopyButtonColumn){
				((Button) node).setOnAction( event -> {
					String value = entries.get(row)[1];
					Toolkit toolkit = Toolkit.getDefaultToolkit();
					Clipboard clipboard = toolkit.getSystemClipboard();
					StringSelection Selection = new StringSelection(value);
					clipboard.setContents(Selection, null);
				});
			}
		}

	}

	public void configButtons() {
		R.setText("Done");
		R.setOnAction(event -> {
			if (newEntry){
				deleteEntry();
				SaveEntry();
			}
			exitLayout();
		});
		L.setVisible(false);
		AE.setVisible(false);
		AE.setText("+Add");
		AE.setOnAction(event -> newEntryField(1));
	}

	private ArrayList<String[]> getEntries() {

		ArrayList<String> keys = new ArrayList<>();
		ArrayList<String> values = new ArrayList<>();
		ArrayList<String[]> entries = new ArrayList<>();

		for (Node node: EntryGrid.getChildren()){
			if (GridPane.getColumnIndex(node) == keyColumn){
				keys.add(GridPane.getRowIndex(node), ((TextField) node).getText());
			} else if (GridPane.getColumnIndex(node) == valueColumn){
				values.add(GridPane.getRowIndex(node), ((TextField) node).getText());
			}
		}

		if (keys.size() == values.size()){
			for (int i = 0; i < keys.size(); i++)
				entries.add(new String[] {keys.get(i), values.get(i)});
		}
		return entries;
	}

	@Override
	public ProcessEntry getEntry(){
		ProcessEntry entry = new ProcessEntry();
		entry.setEntries(getEntries());

		String Date = DateUtils.getCurrentDate();
		String file = StringUtils.generateSecureRandomHash(32);

		entry.setFileName(file);
		entry.setTitle(name.getText());
		entry.setURL(url.getText());
		entry.setModifiedDate(Date);
		entry.setEntries(getEntries());

		return entry;
	}

	public void SaveEntry() {

		ProcessEntry entry = getEntry();
		String entrycontent = Encryption.encryptString(entry.getEntryJSONObject().toString(), AesKeyManager.getAesKey());
		Entries.storeEntry(entrycontent, entry.getFileName());

		if (context != null) {
			context.refreshLayout();
		}
	}

	public void deleteEntry(){
		Entries.deleteEntry(this.currentEntryFileName);
	}

	@Override
	public void configEntryFields(Font font, String Style, boolean editAccess, boolean hideCopyButton) {

		for (Node node : EntryGrid.getChildren()) {

			int column = GridPane.getColumnIndex(node);

			if (column == keyColumn || column == valueColumn) {

				((TextField) node).setEditable(editAccess);
				((TextField) node).setFont(font);
				node.setStyle(Style);
			}
		}
		url.setFont(font);
		url.setEditable(editAccess);
		url.setStyle(Style);

		name.setFont(font);
		name.setEditable(editAccess);
		name.setStyle(Style);

		AE.setVisible(editAccess);

		for (Button d: deleteBtns) d.setVisible(editAccess);
	}

	@Override
	public void setSaveOnExit(boolean value){
		this.newEntry = value;
	}

	@Override
	public void setContext(PasswordDashboard context){
		this.context =  context;
	}

	public void newEntryField(int count) {
		int totalEntries = EntryGrid.getRowCount();
		int max = MaxEntryFields - totalEntries;
		count = Math.min(count, (max));

		if (count == 0) {
			return;
		}

		List<List<Node>> grid = new ArrayList<>();

		for (int i = 0; i < count; i++) {
			List<Node> row = new ArrayList<>();

			TextField KEY = new TextField();
			TextField VALUE = new TextField();
			Button C = new Button();

			C.setStyle("-fx-padding: 7px;\r\n"
					+ "    -fx-background-color: #FFFFFF;\r\n"
					+ "    -fx-background-radius: 4px;\r\n"
					+ "    -fx-border-radius: 4px;\r\n"
					+ "    -fx-border-width: 0.2px;\r\n"
					+ "    -fx-border-color: #222222;");

			try {
				ImageView imageView = new ImageView(Main.class.getResource("images/icons/copy.png").toExternalForm());
				imageView.setFitHeight(16);
				imageView.setFitWidth(16);

				C.setGraphic(imageView);
			} catch (Exception e) {
				C.setText("Copy");
			}

			KEY.setAlignment(Pos.CENTER);
			row.add(keyColumn, KEY);
			row.add(valueColumn, VALUE);
			row.add(2, C);

			grid.add(row);
		}

		createEntryGrid(grid, totalEntries);

	}

	public void repositionEntries(int deletedItemIndex) {
		ArrayList<Node> nodes = new ArrayList<>(EntryGrid.getChildren());

		for (Node item : nodes) {
			int itemRow = GridPane.getRowIndex(item);
			if (itemRow > deletedItemIndex) {
				EntryGrid.getChildren().remove(item);
				GridPane.setConstraints(item, GridPane.getColumnIndex(item), itemRow-1);
				EntryGrid.getChildren().add(item);
			}
		}
	}

	public void createEntryGrid(List<List<Node>> gridcontent, int tail) {

		int x = 0, y = tail;

		for (List<Node> row : gridcontent) {

			Button delete_row_btn = new Button();

			try {
				ImageView delete_img = new ImageView(Main.class.getResource("images/icons/delete.png").toExternalForm());
				delete_img.setFitHeight(13.5);
				delete_img.setFitWidth(13.5);
				delete_row_btn.setGraphic(delete_img);
			} catch (Exception e) {
			}

			delete_row_btn.setOnMouseClicked(action -> {
				int deletedItemIndex = -1;
				for (Node item : row) {
					deletedItemIndex = GridPane.getRowIndex(item);
					EntryGrid.getChildren().remove(item);
				}
				repositionEntries(deletedItemIndex);
			});

			delete_row_btn.setStyle("-fx-padding: 7px;\r\n"
					+ "    -fx-background-color: #FFFFFF;\r\n"
					+ "    -fx-background-radius: 4px;\r\n"
					+ "    -fx-border-radius: 4px;\r\n"
					+ "    -fx-border-width: 0.2px;\r\n"
					+ "    -fx-border-color: #222222;");

			row.add(delete_row_btn);
			deleteBtns.add(delete_row_btn);

			for (Node item : row) {
				GridPane.setHalignment(item, HPos.CENTER);
				GridPane.setConstraints(item, x, y);
				EntryGrid.getChildren().add(item);
				x++;
			}
			x = 0;
			y++;
		}

		entrypane.setMinHeight((EntryGrid.getPrefHeight()));

	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
	}

}
