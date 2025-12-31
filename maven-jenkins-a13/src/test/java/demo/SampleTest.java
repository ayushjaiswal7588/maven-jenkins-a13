package demo;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void case11() {
		Reporter.log("This is case 11", true);
	}
}
