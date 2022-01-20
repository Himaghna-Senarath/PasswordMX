package passwordmanagerx.Data;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import passwordmanagerx.utils.JsonUtils;

public class ProcessEntry {
	
	private JSONObject data, Entry;
	
	private String Title, ModifiedDate, URL, FileName;
	
	private ArrayList<String[]> metadata, entries, special;

	public ProcessEntry(){
		this(new JSONObject());
	}

	public ProcessEntry(JSONObject Data) {
		setDefaultValues();
		
		setEntry(Data);
		
		if (Data.has("Entry")) {
			Entry = Data.getJSONObject("Entry");
			
			if (Entry.has("Title")) {
				Title = Entry.getString("Title");
			} 
			if (Entry.has("ModifiedDate")) {
				ModifiedDate = Entry.getString("ModifiedDate");
			} 
			if (Entry.has("URL")) {
				URL = Entry.getString("URL");
			} 
			if (Entry.has("File")) {
				FileName = Entry.getString("File");
			} 
			if (Entry.has("Entries")) {
				JSONArray entriesJA = Entry.getJSONArray("Entries");
				entries = new ArrayList<>();
				
				for (Object obj : entriesJA) {
					entries.add(JsonUtils.getFirstItemInJsonObj((JSONObject) obj));
				}
			}
			if (Entry.has("Special")) {
				JSONArray entriesJA = Entry.getJSONArray("Special");
				special = new ArrayList<>();
				
				for (Object obj : entriesJA) {
					special.add(JsonUtils.getFirstItemInJsonObj((JSONObject) obj));
				}
			}
		} 
		
	}
	
	private void setDefaultValues() {
		ModifiedDate = Title = URL = "";

		metadata = new ArrayList<>();
		special = new ArrayList<>();
		entries = new ArrayList<>();

		metadata.add(new String[] {"", ""});
		special.add(new String[] {"", ""});
		entries.add(new String[] {"Account Name", ""});
		entries.add(new String[] {"Password", ""});
		entries.add(new String[] {"Other", ""});

	}

	public JSONObject getEntry() {
		return Entry;
	}

	public ArrayList<String[]> getMetadata() {
		return metadata;
	}

	public ArrayList<String[]> getSpecial() {
		return special;
	}

	public ArrayList<String[]> getEntries() {
		return entries;
	}

	public String getURL() {
		return URL;
	}
	
	public String getFileName() {
		return FileName;
	}

	public String getModifiedDate() {
		return ModifiedDate;
	}

	public String getTitle() {
		return Title;
	}

	public void setEntry(JSONObject data) {
		this.data = data;
	}

	public void setMetadata(ArrayList<String[]> metadata) {
		this.metadata = metadata;
		this.data = JsonUtils.constructEntryObject(this.metadata, this.entries);
	}

	public void setSpecial(ArrayList<String[]> special) {
		this.special = special;
		this.data = JsonUtils.constructEntryObject(this.metadata, this.entries);
	}

	public void setEntries(ArrayList<String[]> entries) {
		this.entries = entries;
		this.data = JsonUtils.constructEntryObject(this.metadata, this.entries);
	}

	private void setmd(){
		ArrayList<String[]> nmetadata = new ArrayList<>();
		nmetadata.add(new String[] {"Title", this.Title});
		nmetadata.add(new String[] {"ModifiedDate", this.ModifiedDate});
		nmetadata.add(new String[] {"URL", this.URL});
		nmetadata.add(new String[] {"File", this.FileName});
		setMetadata(nmetadata);
	}

	public void setURL(String URL) {
		this.URL = URL;
		setmd();
	}

	public void setFileName(String FileName) {
		this.FileName = FileName;
		setmd();
	}

	public void setModifiedDate(String ModifiedDate) {
		this.ModifiedDate = ModifiedDate;
		setmd();
	}

	public void setTitle(String Title) {
		this.Title = Title;
		setmd();
	}

	public JSONObject getEntryJSONObject() {
		return data;
	}

}
