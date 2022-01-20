package passwordmanagerx.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtils {
	
	public static String getCurrentDate() {
		
		String date = "?";
		
		try {
			LocalDate current = LocalDate.now();
			date = current.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;
	}

}
