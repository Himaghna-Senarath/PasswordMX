package passwordmanagerx.ciphertools;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;

import javax.crypto.Cipher;

public final class Encryption {
	
	public static String encryptString(String Data, Key AesKey) {
		byte[] encryptedData = null;
		try {
			Cipher cipher = Cipher.getInstance("AES");
			cipher.init(Cipher.ENCRYPT_MODE, AesKey);
		    encryptedData = cipher.doFinal(Data.getBytes("UTF-8"));

			// System.out.println("ORIGINAL: " + Data);
			// System.out.println("UTF-8 BYTES: " + Data.getBytes("UTF-8"));
			// System.out.println("ENCRYPTED: " + new String(encryptedData));
			// System.out.println("BASE64: \n" + Base64.getEncoder().encodeToString(encryptedData));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Base64.getEncoder().encodeToString(encryptedData);

	}
}
