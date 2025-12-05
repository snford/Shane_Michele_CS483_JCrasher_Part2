
import edu.gatech.cc.jcrasher.runtime.FilteringTestCase;

import junit.framework.*;

public class SimpleCalcTest1 extends FilteringTestCase {

	public SimpleCalcTest1(String pName) {
		super(pName);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(SimpleCalcTest1.class);
	}

	public static Test suite() {
		return new TestSuite(SimpleCalcTest1.class);
	}

	/**
	 * Executed before each testX().
	 * Resets static fields of each user class (except this).
	 */
	protected void setUp() {
		edu.gatech.cc.jcrasher.runtime.reinit.ClassRegistry.resetClasses();	//re-initialize static fields of previously loaded classes
		//my setUp() code goes here..
	}

	/**
	 * Executed after each testX()
	 */
	protected void tearDown() {
		//my tearDown() code goes here..
	}



	/********** Generated testcases **********/

	public void test0() throws Throwable {
		try {
			SimpleCalc s1 = new SimpleCalc();
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test1() throws Throwable {
		try {
			int i1 = -1;
			int i2 = -1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test2() throws Throwable {
		try {
			int i1 = -1;
			int i2 = 0;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test3() throws Throwable {
		try {
			int i1 = -1;
			int i2 = 1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test4() throws Throwable {
		try {
			int i1 = 0;
			int i2 = -1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test5() throws Throwable {
		try {
			int i1 = 0;
			int i2 = 0;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test6() throws Throwable {
		try {
			int i1 = 0;
			int i2 = 1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test7() throws Throwable {
		try {
			int i1 = 1;
			int i2 = -1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test8() throws Throwable {
		try {
			int i1 = 1;
			int i2 = 0;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test9() throws Throwable {
		try {
			int i1 = 1;
			int i2 = 1;
			SimpleCalc.divide(i1, i2);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test10() throws Throwable {
		try {
			int[] i1 = (int[])null;
			SimpleCalc.doubleArray(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test11() throws Throwable {
		try {
			int[] i1 = SimpleCalc.doubleArray((int[])null);
			SimpleCalc.doubleArray(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test12() throws Throwable {
		try {
			int[] i1 = SimpleCalc.doubleArray(SimpleCalc.doubleArray((int[])null));
			SimpleCalc.doubleArray(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test13() throws Throwable {
		try {
			int i1 = -1;
			SimpleCalc.sumUpTo(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test14() throws Throwable {
		try {
			int i1 = 0;
			SimpleCalc.sumUpTo(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}

	public void test15() throws Throwable {
		try {
			int i1 = 1;
			SimpleCalc.sumUpTo(i1);
		}
		catch (Exception e) {dispatchException(e);}
	}
}