package tests;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BeforeAndAfterAnnotations {
	
	@Test
	public void test1()
	{
		System.out.println("Test 1");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test 2");
	}
	
	@BeforeEach
	public void startTestMethod()
	{
		System.out.println("Test method started");
	}
	
	@AfterEach
	public void finishTestMethod()
	{
		System.out.println("Test method finished");
	}
	
	@BeforeAll
	public static void startScenario()
	{
		System.out.println("Test Scenario started");
	}
	
	@AfterAll
	public static void finishedScenario()
	{
		System.out.println("Test Scenario finished");
	}

}
