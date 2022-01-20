package passwordmanagerx.ui.controllers.prompts;

import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;

public class SelectPath {
    String selectedPath;

    public void init(Stage stage) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select a location to store password entries");

        File selectedDirectory = directoryChooser.showDialog(stage);
        if(selectedDirectory == null){
            init(stage);
        }else{
            this.selectedPath = selectedDirectory.getAbsolutePath();
        }
    }

    public String getSelectedPath(){
        return this.selectedPath;
    }

}
