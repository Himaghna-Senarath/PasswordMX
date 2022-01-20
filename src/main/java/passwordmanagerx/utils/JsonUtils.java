package passwordmanagerx.utils;

import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class JsonUtils {
	
	/**
	 * entry template: <a href="file:../Resources/Other/exampleentry.json">exampleentry.json</a>
	 * 
	 * @param metadata
	 * @param itementries
	 */
	public static JSONObject constructEntryObject(ArrayList<String[]> metadata, ArrayList<String[]> itementries) {
		
		JSONArray entries = new JSONArray();
		
		for (String[] entry : itementries) {
			entries.put(new JSONObject().put(entry[0],entry[1]));
		}

		JSONObject Entry = new JSONObject();
		
		for (String[] entry: metadata) {
			Entry.put(entry[0], entry[1]);
		}
		
		Entry.put("Entries" , entries);
		
		JSONObject wrapper = new JSONObject();
		
		wrapper.put("Entry" , Entry);
		
		return wrapper;
	}
	
	/**
	 * returns the first key:value pair in a JSON object
	 * 
	 * @param jsonobj
	 * @return key:value
	 */
	public static String[] getFirstItemInJsonObj(JSONObject jsonobj) {
						
		Iterator<String> keys = jsonobj.keys();
		 
		String key = keys.next(); 
		
		String value = jsonobj.optString(key);
		
		String[] keyvalue = {key, value};
				
		return keyvalue;
	}

}
