package passwordmanagerx.Data;

import org.json.JSONException;
import org.json.JSONObject;
import passwordmanagerx.ciphertools.AesKeyManager;
import passwordmanagerx.ciphertools.Decryption;
import passwordmanagerx.utils.Configuration;
import passwordmanagerx.utils.FileUtils;
import passwordmanagerx.utils.StringUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Entries {

    private static Configuration config = new Configuration();

    private static final String EntryFolder = config.getValue(Configuration.ConfigItems.PathToEntries) + "\\";
    private static final String Entryprefix = config.getValue(Configuration.ConfigItems.EntryPreFix);
    private static final String EntryFType = ".enc";

    /**
     * @return null if something goes wrong:
     * <p>
     *
     * file does not contain encrypted data
     * given AES key does not match (invalid AES key)
     * file does not contain a valid entry JSONObject
     */
    public static JSONObject getEntryFromFile(File file) {

        String filecontent = FileUtils.read(file);
        if (filecontent != null) {
            String decryptedcontent = Decryption.decryptString(filecontent, AesKeyManager.getAesKey());
            if (decryptedcontent != null) {
                try {
                    return new JSONObject(decryptedcontent);
                } catch (JSONException JSONE) {
                    return null;
                }
            }
        }
        return null;
    }

    private static int isEntry(File file) {
        List<Boolean> checks = List.of(
                Pattern.compile(Entryprefix + "[" + StringUtils.HASH_CHARS + "]{32}" + EntryFType).matcher(file.getName()).find()
        );
        int exit = checks.size();
        for (Boolean check : checks) {
            if (!check)
                return exit;
            exit--;
        }
        return exit;
    }

    public static ArrayList<JSONObject> getAllEntries() {
        ArrayList<JSONObject> entries = new ArrayList<>();
        File[] files = new File(EntryFolder).listFiles();

        if (files != null) {
            for (File file : files) {

                if (file.exists() && (isEntry(file) == 0)) {
                    JSONObject entry = getEntryFromFile(file);
                    if (entry != null)
                        entries.add(entry);
                }
            }
        }

        return entries;
    }

    public static void deleteAllEntries() {
        File[] files = new File(EntryFolder).listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.exists() && (isEntry(file) == 0)) {
                    file.delete();
                }
            }
        }
    }

    public static void storeEntry(String content, String fileKey) {
        File dest = new File(EntryFolder + Entryprefix + fileKey + EntryFType);
        FileUtils.create(dest);
        FileUtils.write(dest, content);
    }

    public static boolean deleteEntry(String file) {
        File dest = new File(EntryFolder + Entryprefix + file + EntryFType);
        if (dest.exists() && (isEntry(dest) == 0)) {
            dest.delete();
            return true;
        }
        return false;
    }

    public static String getRandomEntryContent() {
        File[] entriesf = new File(EntryFolder).listFiles();

        if (entriesf != null) {
            List<File> entries = List.of(entriesf);

            for (File entry : entries)
                if (entry.exists() && (isEntry(entry) == 0))
                    return FileUtils.read(entry);
        }
        return null;
    }
}
