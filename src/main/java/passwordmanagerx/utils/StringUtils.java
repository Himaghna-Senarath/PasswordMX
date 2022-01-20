package passwordmanagerx.utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Random;
import java.util.regex.Pattern;

public final class StringUtils {

	public static String HASH_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWYXZabcdefghijklmnopqrstuvwyxz0123456789";

	public static String getResizedString(String Key, int length) {

		while (Key.length() > length) {
			Key = Key.substring(0, Key.length() -1);
		}
				
		while (Key.length() < length) {
			Key = Key + "0";
		}
		return Key;
	}

	public static String generateRandomNumberString(int endrange) {
		
		Random random = new Random();
        Integer number = random.nextInt(endrange);
        
        return number.toString();
	       
	}
	
	public static String generateSecureRandomHash(int length) {
		SecureRandom random = new SecureRandom();
		
	    StringBuilder Hash = new StringBuilder();
	    int randomindex;
	            
	    for (int i = 0; i < length; i++) {
	    	randomindex = random.nextInt(HASH_CHARS.length());
	    	Hash.append(HASH_CHARS.charAt(randomindex));
	    }
	    
	    return Hash.toString();

	}
	
	public static boolean getCharacterRepeatPatterns(String item, int minRepeatlen) {
		
		String repeatpattern = "";
		
        HashSet<String> characterset = new HashSet<String>();

        for (int i = 0; i < item.length(); i++){
            Character character = item.charAt(i);   
            if (Pattern.compile("\\w").matcher(character.toString()).find()) {
            	characterset.add(character.toString());
            }
        }
        
        if (item.length() > characterset.size() + (minRepeatlen-1)) {
        	for (String ncharacter : characterset) {
            	repeatpattern = repeatpattern + "|" + ncharacter+ncharacter+ncharacter+ncharacter;
            	// regex match  
            }	
        }
		
		return false;
	}

	public static String getMD5HashfromString(String key){

		MessageDigest m = null;

		try {
			m = MessageDigest.getInstance("MD5");
		} catch (NoSuchAlgorithmException e)
		{
			e.printStackTrace();
		}

		m.reset();
		m.update(key.getBytes());

		byte[] bytes = m.digest();
		BigInteger bigInt = new BigInteger(1, bytes);

		String Hash = bigInt.toString(16);

		return Hash;
	}

}
