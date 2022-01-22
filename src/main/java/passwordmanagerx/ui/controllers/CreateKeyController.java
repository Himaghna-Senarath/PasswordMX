package passwordmanagerx.ui.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import passwordmanagerx.ciphertools.AesKeyManager;

import passwordmanagerx.utils.*;

import passwordmanagerx.ui.controllers.prompts.SelectPath;

public class CreateKeyController implements Initializable, IAuthenticationFormController {
	
	@FXML private Button createkeybutton;
	@FXML private TextField passwordfield, passwordfieldconfirm;
	@FXML private Label confirmpasslabel, passsecurity, passmessage;
	@FXML private ProgressBar passsecuritybar;
	private Stage stage;

	@FXML
	@Override
	public void onInvoke(ActionEvent event) {
		if (validateInputs())
			next();
	}

	@Override
	public void exitLayout() {
		this.stage = (Stage) createkeybutton.getScene().getWindow();
		stage.close();
	}

	@Override
	public void next() {
		this.stage = (Stage) createkeybutton.getScene().getWindow();

		AesKeyManager.createAndSetAesKey(passwordfield.getText());

		SelectPath selectpath = new SelectPath();
		selectpath.init(this.stage);

		Configuration config = new Configuration();
		config.setValue(Configuration.ConfigItems.PathToEntries, selectpath.getSelectedPath());

		SecurityLogs sLogs = new SecurityLogs();
		sLogs.setValue(SecurityLogs.LogItems.DateKeyCreated, DateUtils.getCurrentDate());

		PasswordDashboard dashboard = new PasswordDashboard();
		dashboard.init(this.stage);
		
	}

	@Override
	public Boolean validateInputs() {

		String mainpassword = passwordfield.getText();
		String mainpasswordconfirmed = passwordfieldconfirm.getText();

		if (mainpassword.equals(mainpasswordconfirmed)) {
			confirmpasslabel.setText("Confirm Password");
			confirmpasslabel.setStyle("-fx-text-fill: black;");
			
			String[] passwordsecurityinfo = PasswordUtils.rankpasswordsecurity(mainpassword);

			if (Double.parseDouble(passwordsecurityinfo[0]) > 6.0 || (PasswordUtils.checkrequiredpasswordchecks(mainpassword))) {
				passsecurity.setText("Password Security " + passwordsecurityinfo[0]);
				
				passmessage.setText("Try " + passwordsecurityinfo[1]);
				passsecuritybar.setProgress((double) Double.parseDouble(passwordsecurityinfo[0].replaceAll("[^0-9.]", "")) / 10);
				
				return true;
				
			} else {
				passsecurity.setText("Password Security " + passwordsecurityinfo[0]);
				
				passmessage.setText("Try " + passwordsecurityinfo[1]);
				passsecuritybar.setProgress((double) Double.parseDouble(passwordsecurityinfo[0].replaceAll("[^0-9.]", "")) / 10);
			}
				
		} else {
			confirmpasslabel.setText("Confirm Password!");
			confirmpasslabel.setStyle("-fx-text-fill: red;");
			passmessage.setText("");

		}
	return false;
		
	}
	
	@Override
	public void init(Stage stage) {

		passwordfield.textProperty().addListener(event -> passwordfield.pseudoClassStateChanged(
				PseudoClass.getPseudoClass("error"),
				validateInputs()));

		passwordfieldconfirm.textProperty().addListener(event -> passwordfieldconfirm.pseudoClassStateChanged(
				PseudoClass.getPseudoClass("error"),
				validateInputs()));
	}
	
	@Override
    public void initialize(URL url, ResourceBundle rb) {
    }

}
