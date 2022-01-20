package passwordmanagerx.ui.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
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
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

public class EntryControllerimpl implements Initializable, EntryController {

	@FXML protected Pane pane;
	@FXML protected Button L, R, AE;
	@FXML protected GridPane entrygrid;
	@FXML protected TextField name, url;

	protected Stage window;
	protected PasswordDashboard context = null;

	List<Node> KeyFields = new LinkedList<>();
	List<Node> ValueFields = new LinkedList<>();

	int MaxEntryFields = 3;
	boolean newEntry = false;
	String currentEntryFileName = "";

	@Override
	public void exitLayout() {
		if (window != null) {
			window.close();
			window.hide();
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

		stage.setResizable(false);
		pane.requestFocus();
		configButtons();

		createEntryFields();
		populateEntryFields(new ProcessEntry());
	}

	@Override
	public void populateEntryFields(ProcessEntry data) {
		int KeyColumn = 0, ValueColumn = 1, CopyButtonColumn = 2;

		this.currentEntryFileName = data.getFileName();
 		this.name.setText(data.getTitle());
		this.url.setText(data.getURL());

		ArrayList<String[]> entries = data.getEntries();

		for (Node node : entrygrid.getChildren()) {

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
	}

	private ArrayList<String[]> getEntries() {

		ArrayList<String> keys = new ArrayList<>();
		ArrayList<String> values = new ArrayList<>();
		ArrayList<String[]> entries = new ArrayList<>();

		for (Node node: entrygrid.getChildren()){
			if (GridPane.getColumnIndex(node) == 0){
				keys.add(GridPane.getRowIndex(node), ((TextField) node).getText());
			} else if (GridPane.getColumnIndex(node) == 1){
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
		for (Node field : KeyFields) {
			((TextField) field).setFont(font);
			field.setStyle(Style);
			((TextField) field).setEditable(editAccess);
		}
		for (Node field : ValueFields) {
			((TextField) field).setFont(font);
			field.setStyle(Style);
			((TextField) field).setEditable(editAccess);
		}
		url.setFont(font);
		url.setEditable(editAccess);
		url.setStyle(Style);

		name.setFont(font);
		name.setEditable(editAccess);
		name.setStyle(Style);
	}

	@Override
	public void setSaveOnExit(boolean value){
		this.newEntry = value;
	}

	@Override
	public void setContext(PasswordDashboard context){
		this.context =  context;
	}

	public void createEntryFields() {
		List<List<Node>> grid = new ArrayList<>();
		
		for (int i = 0; i< MaxEntryFields; i++) {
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

			KeyFields.add(KEY);
			ValueFields.add(VALUE);

			KEY.setAlignment(Pos.CENTER);
			row.add(0, KEY);
			row.add(1, VALUE);
			row.add(2, C);
			grid.add(row);
		}
		
		createEntryGrid(grid);

	}

	public void createEntryGrid(List<List<Node>> gridcontent) {

		int x = 0, y = 0;
		GridPane grid = entrygrid;

		for (List<Node> row : gridcontent) {

			for (Node item : row) {
				GridPane.setHalignment(item, HPos.CENTER);
				GridPane.setConstraints(item, x, y);
				grid.getChildren().add(item);
				x++;
			}
			x = 0;
			y++;
		}

	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
	}

}
