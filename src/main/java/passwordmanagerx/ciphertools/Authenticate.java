package passwordmanagerx.ciphertools;

import passwordmanagerx.Data.Entries;

public final class Authenticate {
	
	/**
	 * 
	 * @return
	 * 
	 * 0 : authentication failed<br>
	 * 1 : authentication succeeded<br>
	 * 2 : no entries available to test password<br>
	 * 
	 */
	
	public static int authenticateMasterPassword(String MasterPassword) {		
		AesKeyManager.createAndSetAesKey(MasterPassword);
				
		String data = Entries.getRandomEntryContent();

		if (data != null) {
			String result = Decryption.decryptString(data, AesKeyManager.getAesKey());

			return (result) != null ? 1 : 0;
		} else {
			return 2;
		}
	}
}
