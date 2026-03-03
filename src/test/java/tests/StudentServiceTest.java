package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import service.StudentService;
import student.Student;

public class StudentServiceTest {
	
	@Test
	@DisplayName("Test to get student list")
	public void getStudentTestUsingAssertTrueAndFalse()
	{
		StudentService service = new StudentService();
		List<Student> students = service.getStudents();
		Student student = new Student(1,"Ramesh");
		service.addStudent(student);
		boolean actualResult = students.isEmpty(); 
		
//		assertTrue(actualResult,"List is not empty..");
//		assertTrue(()->actualResult,"List is not empty..");
		
		assertFalse(actualResult,"List is empty..");
		assertFalse(() -> actualResult);
	}
	
	
	@Test
	@Disabled("Disabled until bud #20 is fixed")
	public void failTestCase()
	{
		fail();
	}
	
	
	@Test
	public void getStudentByIdTestUsingAssertNullAndNotnull()
	{
		StudentService service = new StudentService();
		Student student = new Student(1,"Ramesh");
		service.addStudent(student);
		Student actualStudent = service.getStudentById(1);
		
//		assertNull(actualStudent,"Student with particular id does not exist..");
//		assertNull(actualStudent,()->"Student with particular id does not exist..");
		
		assertNotNull(actualStudent);
	}
	
	
}
