package passwordmanagerx.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Scanner;

/**
 *
 * file operations
 *
 * Supported:
 * Read, Write, Append, Delete, Create, Empty,
 *
 */
public class FileUtils {

    public enum FileOperations {
        R("READ"),
        W("WRITE"),
        A("APPEND"),
        D("DELETE"),
        C("CREATE"),
        E("EMPTY");

        private final String description;

        FileOperations(String description) {
            this.description = description;
        }
    }

    public static String read(File dest) {
        try {
            Scanner r = new Scanner(dest);
            StringBuilder out = new StringBuilder();
            while (r.hasNextLine()) {
                out.append(r.nextLine());
            }
            r.close();
            return out.toString();
        } catch (FileNotFoundException fnfe){
            return null;
        }
    }

    public static boolean write(File dest, String in, boolean append){
        try {
            String content = in;
            if (append)
                content = FileUtils.read(dest) + in;
            FileOutputStream outputStream = new FileOutputStream(dest);
            byte[] strToBytes = content.getBytes();
            outputStream.write(strToBytes);
            outputStream.close();
            return true;
        } catch (IOException ioe){
            return false;
        }
    }

    public static boolean write(File dest, String in){
        // append -> false
        return write(dest, in, false);
    }

    public static boolean write(String dest, String in){
        return write(new File(dest), in);
    }

    public static boolean delete(File file){
        return file.delete();
    }

    /**
     * @return
     *
     * 0 : file created
     * 1 : file already exists
     * 2 : IOException
     */
    public static int create(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
                return 0;
            }
            return 1;
        } catch (IOException ioe) {
            return 2;
        }
    }

    public static int create(String file){
        return create(new File(file));
    }

    public static void empty(File file){
        write(file, "", false);
    }
}
