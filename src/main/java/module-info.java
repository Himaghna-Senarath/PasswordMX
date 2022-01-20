module passwordmanagerx {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.json;
    requires java.desktop;

    opens passwordmanagerx to javafx.fxml;
    opens passwordmanagerx.ui.controllers;

    exports passwordmanagerx.ui.controllers;
    exports passwordmanagerx.Data;
    exports passwordmanagerx;
    exports passwordmanagerx.ui.controllers.prompts;
    opens passwordmanagerx.ui.controllers.prompts;
}