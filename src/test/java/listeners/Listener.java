// Listener.java
package listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;

import utils.Log;

public class Listener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        Log.info("SUITE STARTED: " + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        Log.info("SUITE FINISHED: " + suite.getName());
    }
}
