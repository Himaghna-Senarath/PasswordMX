package passwordmanagerx.ui.controllers.prompts;


import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import passwordmanagerx.Main;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

public class Error {

    Dialog<ButtonType> dialog;

    public void init(Exception e, System.Logger.Level level) {

        String ok = "Ok";
        String sft = "Details";

        if (dialog == null) {
            dialog = new Dialog<>();
            dialog.setOnHiding(event -> quit());

            ButtonType okB = new ButtonType(ok, ButtonBar.ButtonData.CANCEL_CLOSE);
            ButtonType sd = new ButtonType(sft, ButtonBar.ButtonData.LEFT);

            dialog.setContentText("There was a error: " + e.toString());
            dialog.getDialogPane().getButtonTypes().addAll(okB, sd);
            DialogPane dialogPane = dialog.getDialogPane();

            try {
                dialogPane.getStylesheets().add(Objects.requireNonNull(Main.class.getResource("style/application.css")).toExternalForm());
            } catch (Exception ignored) {
            }
        }

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent()) {
            if (result.get().getText().equals(ok)) {
                dialog.close();
                if (level == System.Logger.Level.ERROR)
                    quit();
            } else if (result.get().getText().equals(sft)) {

                Text errorDetails = new Text(
                        e.toString() + "\n\n" + (e.getStackTrace().length >= 2 ?  (e.getStackTrace()[1].toString()) : "?"));
                ScrollPane sp = new ScrollPane(errorDetails);
                errorDetails.setWrappingWidth(550);
                Pane p = new Pane();
                p.setMaxWidth(550);
                p.setMaxHeight(400);
                p.getChildren().addAll(sp);
                Stage stg = new Stage();
                stg.setScene(new Scene(p));
                stg.show();
                dialog.close();
                if (level == System.Logger.Level.ERROR)
                    quit();
            }
        }
    }

    public void quit() {
        if (Main.entryStage != null)
            Main.entryStage.close();
        if (Main.primaryStage != null)
            Main.primaryStage.close();
    }
}
