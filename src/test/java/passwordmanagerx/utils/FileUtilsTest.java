package passwordmanagerx.utils;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.imageio.IIOException;
import java.io.*;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

class FileUtilsTest {

    static File TestDir;

    @BeforeAll
    static void setTestDir(){
        try {
            TestDir = new File(FileUtilsTest.class
                    .getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI()).getParentFile();
            TestDir = new File(TestDir + "/TestArea");
        } catch (URISyntaxException ignored){
        }
    }

    @Test
    void TestCreate() {
        File test = new File(TestDir.toString() +
                "/FileCreatedby_FileUtils0");
        FileUtils.create(test);
        Assertions.assertTrue(test.exists());
    }

    @Test
    void TestDelete(){
        try {
            File test = new File(TestDir.toString() +
                    "/FileCreatedby_FileUtils2");
            test.createNewFile();
            FileUtils.delete(test);
            Assertions.assertFalse(test.exists());
        } catch (IOException ioe){
            ioe.printStackTrace();
        }
    }

    @Test
    void TestWrite(){
        try {
            File test = new File(TestDir.toString() +
                    "/FileCreatedby_FileUtils1");
            test.createNewFile();

            FileUtils.write(test, "0xA0");

            Scanner f = new Scanner(test);
            Assertions.assertEquals(f.nextLine(), "0xA0");
            f.close();

        } catch (IOException ioe){
            ioe.printStackTrace();
        }
    }

    @Test
    void TestRead(){
        try{

            File test = new File(TestDir.toString() +
                "/FileCreatedby_FileUtils1");
            test.createNewFile();

            FileOutputStream outputStream = new FileOutputStream(test);
            outputStream.write("0xA0".getBytes());
            outputStream.close();

            Scanner f = new Scanner(test);
            Assertions.assertEquals("0xA0", FileUtils.read(test));
            f.close();
        } catch (IOException ioe){
            ioe.printStackTrace();
        }
    }

    @Test
    void TestAppend(){
        try {
            File test = new File(TestDir.toString() + "/FileCreatedby_FileUtils3");

            FileUtils.write(test,"0x0A", false);

            FileUtils.write(test,"+0x0X", true);

            Scanner s = new Scanner(new FileInputStream(test));
            Assertions.assertEquals("0x0A+0x0X", s.nextLine());
            s.close();

        } catch (IOException ioe){
            ioe.printStackTrace();
        }

    }

    @AfterAll
    static void DeleteAllTestFiles(){
        for (File file: TestDir.listFiles()) {
            if (file.getName().startsWith("FileCreatedby_FileUtils"))
                file.delete();
        }
    }

}