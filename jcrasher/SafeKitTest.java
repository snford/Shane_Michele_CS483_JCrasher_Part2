
import junit.framework.*;

public class SafeKitTest extends TestCase {

	public SafeKitTest(String pName) {
		super(pName);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(SafeKitTest.class);
	}

	public static Test suite() {
		TestSuite suite= new TestSuite();
		suite.addTestSuite(SafeKitTest1.class);
		suite.addTestSuite(SafeKitTest2.class);
		suite.addTestSuite(SafeKitTest3.class);
		suite.addTestSuite(SafeKitTest4.class);

		return suite;
	}

}