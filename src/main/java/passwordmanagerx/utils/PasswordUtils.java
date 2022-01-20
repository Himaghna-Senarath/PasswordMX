package passwordmanagerx.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PasswordUtils {

	/**	 
	 * @return {rank, comment}
	 */
	public static String[] rankpasswordsecurity(String password) {
				
		int rank = 0;
		
		double rankscore = 0;
		
		double maxsecurity = 20;
		
		List<String> messages = new ArrayList<>();
				
		String[][] requiredpasswordsecuritychecks = {
				{".{8,64}", "atleast 8 characters"}, 
				{"[a-z]", "a lowercase character"},
				{"[A-Z]", "a uppercase character"},
				{"[0-9]", "a numeric character"},
				{"[!@#$%^&*]", "a special character"}
		};
		
		String[][] mediumpasswordsecuritychecks = {
				{"[a-z]{5,64}", "atleast 6 lowercase characters"},
				{"[A-Z]{1,64}", "atleast 2 uppercase characters"},
				{"[0-9]{2,64}", "atleast 3 numeric characters"},
				{".{12,64}", "12 characters"}, 
				{"[!@#$%^&*]{3,64}", "3 special characters"},
		};
		
		String[][] badpatterns = {
			{"abc|xyz|123|AAA", "common patterns"},
			{"000000|111111|222222|333333|444444|555555|666666|777777|888888|999999", "repeated numbers"},
			{"password|qwerty|pokemon|superman|default|computer|passw0rd|welcome|picture1", "common words"},
			{" ", "space charcters"}
		};
		
		
		for (String[] check: requiredpasswordsecuritychecks) {
			
			Pattern pattern = Pattern.compile(check[0]);
		    Matcher match = pattern.matcher(password);
		    if (match.find()) {
		    	rank+=7/5;
		    } else {
				messages.add("adding " + check[1]);
		    }
		}
		
		for (String[] check: mediumpasswordsecuritychecks) {
			
			Pattern pattern = Pattern.compile(check[0]);
		    Matcher match = pattern.matcher(password);
		    if (match.find()) {
		    	rank+=13/5;
		    } else {
				messages.add("adding " + check[1]);
		    }
		}
		
		for (String[] check: badpatterns) {
			
			Pattern pattern = Pattern.compile(check[0]);
		    Matcher match = pattern.matcher(password);
		    if (match.find()) {
		    	rank=0;
		    	messages.add(0, "removing " + check[1]);
		    } 
		}
		
		rank+=(password.length() * (((double) rank / 2) / 15.0));
				
		if (rank >= 20) {
			rank = 20;
		}
		
		if (rank > 0) {
			rankscore = ((double) rank / 2);
		} 
		
		messages.add("");
		
		String[] result = {Double.toString(rankscore), messages.get(0)};

		return result;
		
	}
	
	public static boolean checkrequiredpasswordchecks(String password) {
				
		String[][] requiredpasswordsecuritychecks = {
				{".{8,64}", "atleast 8 characters"}, 
				{"[a-z]", "a lowercase character"},
				{"[A-Z]", "a uppercase character"},
				{"[0-9]", "a numeric character"},
		};
		
		for (String[] check: requiredpasswordsecuritychecks) {
			
			Pattern pattern = Pattern.compile(check[0]);
		    Matcher match = pattern.matcher(password);
		    if (!match.find()) {
		    	return false;
		    }
		}
		
		return true;	
	}
}
