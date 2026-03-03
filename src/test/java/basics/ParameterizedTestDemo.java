package basics;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ParameterizedTestDemo {
	
	@ParameterizedTest
	@ValueSource(ints = {1,4,5,6,2})
	void paraInt(int num)
	{
		boolean condition = num>4;
		Assertions.assertTrue(condition);
	}
	@ParameterizedTest
//	@ValueSource(strings = {"racecar","radar","abc"})
	@MethodSource("dataprovider")
	void isPlaindrome(String str)
	{
		String reverse = new StringBuilder(str).reverse().toString();
		Assertions.assertEquals(str, reverse);
	}
	
	static String[] dataprovider()
	{
		return new String[] {"racecar","radar","abc"};
	}
	
	@ParameterizedTest
	@CsvSource({
			"apple, 100",
			"orange, 50"})
	void csvProvider(String name,int price)
	{
		if(name.equals("apple"))
			Assertions.assertEquals(100,price);
		else
			Assertions.assertEquals(50, price);
	}
}
