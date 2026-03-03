package basics;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FirstProgram {
	
	@Test
	void testAddition()
	{
		Calculator calculator = new Calculator();
		int res = calculator.addition(10, 20);
		Assertions.assertEquals(30, res);
	}
}
