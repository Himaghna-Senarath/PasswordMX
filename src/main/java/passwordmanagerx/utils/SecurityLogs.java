package passwordmanagerx.utils;

import org.json.JSONException;
import org.json.JSONObject;
import passwordmanagerx.ui.controllers.prompts.Error;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;

public final class SecurityLogs {

    JSONObject config;
    File sifile;
    Error error = new Error();

    public enum LogItems {
        DateLastLogin("DateLastLogin", null, String.class),
        DateLastLoginAttempt("DateLastLoginAttempt", null, String.class),
        DateLastReset("DateLastReset", null, String.class),
        DateKeyCreated("DateKeyCreated", null, String.class),
        DateLastSession("DateLastSession", null, String.class);


        private final String Key;
        private final Object defaultval;
        private final Object type;

        LogItems(String Key, Object defaultval, Object type) {
            this.Key = Key;
            this.defaultval = defaultval;
            this.type = type;
        }

        public String getKey() {
            return Key;
        }

        public Object getDefaultval() {
            return defaultval;
        }

        public Object getType() {
            return type;
        }
    }

    public SecurityLogs() {
        try {
            sifile = new File(configfolder(), "securityInfo.json");

            if (!sifile.exists())
                createsifile();

            String content = new String(Files.readAllBytes(java.nio.file.Paths.get(sifile.toURI())));

            try {
                config = new JSONObject(content);
            } catch (JSONException jse){
                FileUtils.empty(sifile);
                JSONObject n = new JSONObject();
                FileUtils.write(sifile, n.toString());
                config = n;
            }

        } catch (IOException ioe){
            error.init(ioe, System.Logger.Level.ERROR);
        }
    }

    public void createsifile(){
        try {
            sifile = new File(configfolder(), "securityInfo.json");
            sifile.createNewFile();
        } catch (IOException ioe) {
            error.init(ioe, System.Logger.Level.ERROR);
        }
    }

    public File configfolder() {
        File folder;
        try {
            folder = new File(Configuration.class.getProtectionDomain().getCodeSource().getLocation()
                    .toURI()).getParentFile();

        } catch (URISyntaxException i) {
            error.init(i, System.Logger.Level.ERROR);
            return null;
        }
        return folder;
    }

    public String getValue(LogItems key) {
        if (config == null) return null;
        if (config.has(key.getKey())) return config.getString(key.getKey());
        setValue(key, (String) key.defaultval);
        return (String) key.defaultval;
    }

    public void setValue(LogItems key, String value){
        if (config == null) return;
        if (config.has(key.getKey())) config.remove(key.getKey());
        config.put(key.getKey(), value);
        updateLogFile();
    }

    private void updateLogFile() {
        try {
            FileWriter fw = new FileWriter(sifile, false);
            fw.write((String.valueOf(config)));
            fw.close();
        } catch (IOException ioe){
            error.init(ioe, System.Logger.Level.WARNING);
        }

    }

}
