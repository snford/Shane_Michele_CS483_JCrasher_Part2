
import junit.framework.*;

public class SimpleCalcTest extends TestCase {

	public SimpleCalcTest(String pName) {
		super(pName);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(SimpleCalcTest.class);
	}

	public static Test suite() {
		TestSuite suite= new TestSuite();
		suite.addTestSuite(SimpleCalcTest1.class);

		return suite;
	}

}