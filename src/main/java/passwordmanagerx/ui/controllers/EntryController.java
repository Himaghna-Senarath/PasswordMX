package passwordmanagerx.ui.controllers;

import javafx.scene.text.Font;
import passwordmanagerx.Data.ProcessEntry;

public interface EntryController extends ILayoutController {

	/**
	 * configure entry fields
	 *
	 * @param font font
	 * @param Style -fx style
	 * @param editAccess set entry fields editable
	 * @param hideCopyButton hide copy btn row
	 */
	void configEntryFields(Font font, String Style, boolean editAccess, boolean hideCopyButton);

	/**
	 * populate entry fields
	 */
	void populateEntryFields(ProcessEntry data);

	/**
	 * @param value save entry on exit
	 */
	void setSaveOnExit(boolean value);

	/**
	 * @param context set context
	 */
	void setContext(PasswordDashboard context);

	void deleteEntry();

	ProcessEntry getEntry();

	void show();
}
