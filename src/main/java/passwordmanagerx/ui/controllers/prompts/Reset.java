package passwordmanagerx.ui.controllers.prompts;

import javafx.scene.control.*;
import passwordmanagerx.Data.Entries;
import passwordmanagerx.Main;
import passwordmanagerx.ui.controllers.CreateKeyController;
import passwordmanagerx.utils.DateUtils;
import passwordmanagerx.utils.SecurityLogs;

import java.util.Objects;
import java.util.Optional;

public class Reset {

    Dialog<ButtonType> dialog;

    public void init() {

        String reset = "Reset", exit = "Exit";

        if (dialog == null) {
            dialog = new Dialog<>();
            ButtonType exitB = new ButtonType(exit, ButtonBar.ButtonData.CANCEL_CLOSE);
            ButtonType resetB = new ButtonType(reset, ButtonBar.ButtonData.OK_DONE);
            dialog.setContentText("Delete and Reset Everything? \n");
            dialog.getDialogPane().getButtonTypes().addAll(exitB, resetB);
            DialogPane dialogPane = dialog.getDialogPane();

            try {
                dialogPane.getStylesheets().add(Objects.requireNonNull(Main.class.getResource("style/application.css")).toExternalForm());
            } catch (Exception ignored) {
            }
        }

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent()) {
            if (result.get().getText().equals(reset)) {
                reset();
            } else if (result.get().getText().equals(exit)) {
                dialog.close();
            }
        }
    }

    public void reset() {
        Entries.deleteAllEntries();
        SecurityLogs logs = new SecurityLogs();
        logs.setValue(SecurityLogs.LogItems.DateLastReset, DateUtils.getCurrentDate());
        logs.setValue(SecurityLogs.LogItems.DateKeyCreated, null);
        logs.setValue(SecurityLogs.LogItems.DateLastLoginAttempt, null);
        logs.setValue(SecurityLogs.LogItems.DateLastLogin, null);
        Main.loadLayout(Main.class.getResource("fxml/createAccount.fxml"), new CreateKeyController(), Main.class.getResource("style/application.css"));
    }

}
