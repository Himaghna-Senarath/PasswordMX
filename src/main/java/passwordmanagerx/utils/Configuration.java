package passwordmanagerx.utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

public final class Configuration {

    public static JSONObject config;
    File configfile;

    public enum ConfigItems {
        PathToEntries("PathToEntries", "UNSPECIFIED"),
        MaxLoginAttempts("MaxLoginAttempts", "3"),
        EntryPreFix("EntryPrefix", "entry-");

        private final String Key;
        private final String defaultval;

        ConfigItems(String Key, String defaultval) {
            this.Key = Key;
            this.defaultval = defaultval;
        }

        public String getKey() {
            return Key;
        }

        public String getDefaultval() {
            return defaultval;
        }
    }

    public Configuration() {
        try {
            configfile = new File(configfolder(), "config.json");

            if (!configfile.exists())
                createconfigfile();

            String content = new String(Files.readAllBytes(java.nio.file.Paths.get(configfile.toURI())));

            try {
                config = new JSONObject(content);
            } catch (JSONException jse){
                FileUtils.empty(configfile);
                JSONObject n = new JSONObject();
                FileUtils.write(configfile, n.toString());
                config = n;
            }

        } catch (IOException ioe){
            unexpectedError(ioe.toString());
        }
    }

    public void createconfigfile(){
        try {
            configfile = new File(configfolder(), "config.json");
            configfile.createNewFile();
        } catch (IOException ioe) {
            unexpectedError(ioe.toString());
        }
    }

    public File configfolder() {
        File folder;
        try {
            folder = new File(Configuration.class.getProtectionDomain().getCodeSource().getLocation()
                    .toURI()).getParentFile();

        } catch (Exception i) {
            unexpectedError(i.toString());
            return null;
        }
        return folder;
    }

    public String getValue(ConfigItems key) {
        if (config == null) return key.defaultval;
        if (config.has(key.getKey())) return config.getString(key.getKey());
        setValue(key, key.defaultval);
        return getValue(key);
    }

    public void setValue(ConfigItems key, String value){
        if (config == null) return;
        if (config.has(key.getKey())) config.remove(key.getKey());
        config.put(key.getKey(), value);
        updateConfig();
    }

    private void updateConfig() {
        try {
            FileWriter fw = new FileWriter(configfile, false);
            fw.write(String.valueOf(config));
            fw.close();
        } catch (IOException ioe){
            unexpectedError(ioe.toString());
        }

    }

    public void unexpectedError(String msg){
    }
}
