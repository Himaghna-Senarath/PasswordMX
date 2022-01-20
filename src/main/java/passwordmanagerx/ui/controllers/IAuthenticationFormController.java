package passwordmanagerx.ui.controllers;

import javafx.event.ActionEvent;

public interface IAuthenticationFormController {
	/**
	 * initialize components
	 */
	void init();

	/**
	 * after successful authentication
	 */
	void next();

	/**
	 * validate inputs
	 *
	 */
	Boolean validateInputs();

	/**
	 * on user invoking "next"
	 */
	default void onInvoke(ActionEvent event) {
		if (validateInputs())
			next();
	}

	/**
	 * exit layout
	 */
	void exitLayout();

}
