package driver;

import appDomain.ErrorTracker;

public class Driver {

	public static void main(String[] args) {
		
		ErrorTracker et = new ErrorTracker();
		
		et.processErrors("res/log1.txt");
		
		et.printInorder();
		et.printPreorder();
		et.printPostorder();
	}

}
