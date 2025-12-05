
import junit.framework.*;

public class BuggyBoxTest extends TestCase {

	public BuggyBoxTest(String pName) {
		super(pName);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(BuggyBoxTest.class);
	}

	public static Test suite() {
		TestSuite suite= new TestSuite();
		suite.addTestSuite(BuggyBoxTest1.class);
		suite.addTestSuite(BuggyBoxTest2.class);
		suite.addTestSuite(BuggyBoxTest3.class);

		return suite;
	}

}