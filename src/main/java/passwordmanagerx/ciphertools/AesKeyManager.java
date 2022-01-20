package passwordmanagerx.ciphertools;

import java.security.Key;

import javax.crypto.spec.SecretKeySpec;

import passwordmanagerx.utils.StringUtils;

public final class AesKeyManager {
		
	private static Key AesKey = null;
	
	public static int AesKeyLength = 16; 
		
	public static void createAndSetAesKey(String masterpassword) {
		
		String nMasterPassword = StringUtils.getResizedString((StringUtils.getMD5HashfromString(masterpassword)), AesKeyLength);
		
        AesKey = new SecretKeySpec(nMasterPassword.getBytes(), "AES");     
	}
	
	public static void setAesKey(SecretKeySpec Key) {
		AesKey = Key;
	}
	
	public static Key getAesKey () {
		return AesKey;
	}
}
