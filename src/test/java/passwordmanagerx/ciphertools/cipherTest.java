package passwordmanagerx.ciphertools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.security.Key;

class cipherTest {

    @Test
    void TestEncrypt(){
        String mpassword = "1234567891234567";
        AesKeyManager.createAndSetAesKey(mpassword);

        String original = "originaltext";
        String encrypted = Encryption.encryptString(original, AesKeyManager.getAesKey());

        String dec = Decryption.decryptString(encrypted, AesKeyManager.getAesKey());

        Assertions.assertEquals(dec, original);
    }

    @Test
    void TestIncorrectAESkey(){
        String mpassword = "1234567891234567";
        AesKeyManager.createAndSetAesKey(mpassword);

        String original = "originaltext";
        String encrypted = Encryption.encryptString(original, AesKeyManager.getAesKey());

        String incorrectkey = "0000000000000000";
        AesKeyManager.createAndSetAesKey(incorrectkey);

        String dec = Decryption.decryptString(encrypted, AesKeyManager.getAesKey());

        Assertions.assertNull(dec);
    }

    @Test
    void TestAESkeycreation(){

        String password = "password";
        AesKeyManager.createAndSetAesKey(password);
        Key key0 = AesKeyManager.getAesKey();

        AesKeyManager.createAndSetAesKey(password);
        Key key1 = AesKeyManager.getAesKey();
        Assertions.assertEquals(key0, key1);

    }

    @Test
    void TestDifferentAESkeycreation(){
        String password = "2021";

        AesKeyManager.createAndSetAesKey(password);
        Key key0 = AesKeyManager.getAesKey();

        String anotherpassword = "2022";
        AesKeyManager.createAndSetAesKey(anotherpassword);
        Key key1 = AesKeyManager.getAesKey();

        Assertions.assertNotEquals(key0, key1);

    }


}