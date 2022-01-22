package passwordmanagerx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import passwordmanagerx.ui.controllers.*;
import passwordmanagerx.utils.DateUtils;
import passwordmanagerx.utils.SecurityLogs;

import java.io.IOException;
import java.net.URL;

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
			loadLayout(Main.class.getResource("fxml/login.fxml"), new LoginController(), Main.class.getResource("style/application.css"));
 		} else {
			loadLayout(Main.class.getResource("fxml/createAccount.fxml"), new CreateKeyController(), Main.class.getResource("style/application.css"));
		}

		entryStage = new Stage();
	}

	public static void loadLayout(URL res, ILayoutController controller, URL stylesheet) {
		try {
			Parent root;
			FXMLLoader loader = new FXMLLoader(res);
			loader.setController(controller);
			root = loader.load();
			Scene scene = new Scene(root);
			if (stylesheet != null)
				scene.getStylesheets().add(stylesheet.toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
			controller.init(primaryStage);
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
