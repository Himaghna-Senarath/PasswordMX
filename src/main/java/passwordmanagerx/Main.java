package passwordmanagerx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import passwordmanagerx.ui.controllers.EntryController;
import passwordmanagerx.utils.DateUtils;
import passwordmanagerx.utils.SecurityLogs;

import java.io.IOException;
import java.util.Objects;

/**
 *
 * use @Launcher to run
 *
 */
public class Main extends Application {

	public static Stage primaryStage;
	public static Stage entryStage;
	public static EntryController controller = null;

	@Override
	public void start(Stage primaryStage) {

		SecurityLogs securityLogs = new SecurityLogs();
		Main.primaryStage = primaryStage;

		securityLogs.setValue(SecurityLogs.LogItems.DateLastSession, DateUtils.getCurrentDate());

		if (securityLogs.getValue(SecurityLogs.LogItems.DateKeyCreated) != null) {
			login(primaryStage);
		} else {
			createKey(primaryStage);
 		}

		entryStage = new Stage();
	}

	public static void createKey(Stage primaryStage) {
		try {
			Parent root;
			root = FXMLLoader.load(Objects.requireNonNull(Main.class.getResource("fxml/createAccount.fxml")));
			Scene scene = new Scene(root);
			scene.getStylesheets().add(Objects.requireNonNull(Main.class.getResource("style/application.css")).toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
		 
	public static void login(Stage primaryStage) {
		try {
			Parent root;
			root = FXMLLoader.load(Objects.requireNonNull(Main.class.getResource("fxml/login.fxml")));
			Scene scene = new Scene(root);
			scene.getStylesheets().add(Objects.requireNonNull(Main.class.getResource("style/application.css")).toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}

	public static Stage loadEntry(EntryController controller) {
		try {
			FXMLLoader loader = new FXMLLoader(Main.class.getResource("fxml/entrylayout.fxml"));
			loader.setController(controller);
			Parent root = loader.load();
			Scene scene = new Scene(root);
			Stage newstage = entryStage;
			newstage.setScene(scene);
			newstage.show();
			return newstage;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
