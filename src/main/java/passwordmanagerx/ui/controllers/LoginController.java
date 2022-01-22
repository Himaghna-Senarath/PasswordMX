package passwordmanagerx.ui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import passwordmanagerx.Main;
import passwordmanagerx.ciphertools.AesKeyManager;
import passwordmanagerx.ciphertools.Authenticate;
import passwordmanagerx.ui.controllers.prompts.Reset;
import passwordmanagerx.utils.Configuration;
import passwordmanagerx.utils.DateUtils;
import passwordmanagerx.utils.SecurityLogs;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable, IAuthenticationFormController {

	@FXML private TextField mainpasswordfield;
    @FXML private Button loginbutton;
    @FXML private Label passlabel, resetbutton;
	private Reset resetc;

	private int loginAttempts = Integer.parseInt(new Configuration().getValue(Configuration.ConfigItems.MaxLoginAttempts));

	SecurityLogs securitylogs = new SecurityLogs();

	@FXML
	@Override
    public void onInvoke(ActionEvent event) {
		securitylogs.setValue(SecurityLogs.LogItems.DateLastLoginAttempt, DateUtils.getCurrentDate());

		if (validateInputs()) {
			next();
		}
    } 
    
    @Override
    public void exitLayout() {
		Stage stage = (Stage) loginbutton.getScene().getWindow();
		stage.close();
	}
    
    @Override
    public void next() {
    	exitLayout();
		AesKeyManager.createAndSetAesKey(mainpasswordfield.getText());
		securitylogs.setValue(SecurityLogs.LogItems.DateLastLogin, DateUtils.getCurrentDate());

		PasswordDashboard dashboard = new PasswordDashboard();
		dashboard.init(Main.primaryStage);
    }
    
    @Override
	public Boolean validateInputs() {
		String given = mainpasswordfield.getText();
    	if (given.length() > 0) {
	    	if (loginAttempts > 0) {		 
	 		   
				int success = Authenticate.authenticateMasterPassword(given);

				if (success == 1) {
					loginAttempts = 3;
					return true;
				} 
				
				else if (success == 2) {
					force_reset();
				}
				
				else if (success == 0) {
					passlabel.setStyle("-fx-text-fill: red;");
					passlabel.setText("Main Password " + (loginAttempts-1) + "/3 Attempts remaining");
	
					loginAttempts --;	
					
					if (loginAttempts == 0) {
						mainpasswordfield.setText("LOCKED");
						passlabel.setText("LOCKED");
						mainpasswordfield.setEditable(false);
						
					}
				}
	    	}
    	} 
    	return false;
    }

	public void reset() {
		if (resetc == null) {
			resetc = new Reset();
		}
		resetc.init();
	}

	public void force_reset() {
		new Reset().reset();
	}

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

	@Override
	public void init(Stage stage) {
		resetbutton.setOnMouseClicked(event -> reset());
	}
   
}