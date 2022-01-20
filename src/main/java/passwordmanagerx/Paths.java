package passwordmanagerx;

import passwordmanagerx.utils.Configuration;

import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;

public enum Paths {

    ICONPATH(Paths.tryGetCurrentPath() + "images/icons/"),
    STYLESPATH(Paths.tryGetCurrentPath() + "style/");

    private final String path;

    Paths(String path) {
        this.path = path;
    }

    public String getPath(){
        return path;
    }

    public static String tryGetCurrentPath() {
        try {
            return Paths.class.getProtectionDomain().getCodeSource().getLocation().toURI() + "/";
        } catch (URISyntaxException uri_se) {
            return null;
        }
    }

    public InputStream getResource(String ResourceName) {
        InputStream res = getClass().getResourceAsStream(this.getPath() + ResourceName);
        if (res == null)
            invalidFileStructure();
        return res;
    }

    public URI getResourceDIR(){
        URI dir = null;

        try {
            dir = Objects.requireNonNull(getClass().getResource(this.getPath())).toURI();

        } catch (URISyntaxException ignored){}

        if (dir == null)
            invalidFileStructure();

        return dir;
    }

    public static void invalidFileStructure() {
        //System.out.println("Invalid file structure");
    }
}
