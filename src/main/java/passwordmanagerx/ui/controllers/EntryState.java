package passwordmanagerx.ui.controllers;

import javafx.scene.text.Font;
import javafx.stage.Stage;
import passwordmanagerx.Data.ProcessEntry;

public class EntryState {
	EntryController entrycontroller = null;
	Mode currentMode;

	public enum Mode {
		EDITMODE,
		READMODE,
		CREATEMODE,
	}

	public void setEntryController(EntryController nentrycontroller) {
		entrycontroller=nentrycontroller;
	}

	public void exitLayout() {
		if (entrycontroller != null) {
			entrycontroller.exitLayout();
		}
	}

	public void show(){
		if (entrycontroller != null) {
			entrycontroller.show();
		}
	}

	public void setState(EntryState.Mode mode){
		if (mode != currentMode) {
			switch (mode) {
				case EDITMODE, CREATEMODE -> {
					entrycontroller.configEntryFields(
							Font.font("Segoe UI"),
							"-fx-text-box-border: #bbbbbb;" +
									"-fx-focus-color: #222222;",
							true,
							true
					);
					entrycontroller.setSaveOnExit(true);
				}
				case READMODE -> {
					entrycontroller.setSaveOnExit(false);
					entrycontroller.configEntryFields(
							Font.font("Consolas"),
							"-fx-background-insets: 0;" +
									"-fx-padding: 8 6 8 6;" +
									"-fx-faint-focus-color: transparent;" +
									"-fx-border-radius: 2px;" +
									"-fx-border-width: 0.6px;" +
									"-fx-border-color: #aaaaaa;",
							false,
							false);
				}
			}
		}
	}

	public void init(PasswordDashboard dashboardinstance, Stage stage) {
		if (entrycontroller != null) {
			entrycontroller.setContext(dashboardinstance);
			entrycontroller.init(stage);
		}
	}

	public void populateData(ProcessEntry data){
		entrycontroller.populateEntryFields(data);
	}

}
