package passwordmanagerx.ciphertools;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;

import javax.crypto.Cipher;

public final class Decryption {
	
	/**
	 *
	 * @return
	 * returns null if decryption failed<br>
	 */
	public static String decryptString(String data, Key AesKey) {
		String decrypteddata = null;
		
		try {
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, AesKey);
			decrypteddata = new String(cipher.doFinal(Base64.getDecoder().decode(data)), StandardCharsets.UTF_8);

			// BASE64 = data;
			// ENCRYPTED = new String(Base64.getDecoder().decode(data));
			// ORIGINAL = new String(cipher.doFinal(Base64.getDecoder().decode(data)), StandardCharsets.UTF_8);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return decrypteddata;
		
	}

}
