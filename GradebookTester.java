package lab3;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class GradebookTester {

	private GradeBook g1;
	private GradeBook g2;
	
	@Before
	public void setUp() throws Exception {
		g1 = new GradeBook(5);
		g2 = new GradeBook(5);
		
		g1.addScore(25);
		g1.addScore(50);
		
		g2.addScore(75);
		g2.addScore(90);
		g2.addScore(100);
		
	}

	@After
	public void tearDown() throws Exception {
		g1 = null;
		g2 = null;
	}

	@Test
	public void testAddScore() {
		assertTrue(g1.toString().equals("25.0 50.0 "));
	    assertEquals(2, g1.getScoreSize());
	}

	@Test
	public void testSum() {
		assertEquals(75.0, g1.sum(), 0.0001);     
	    assertEquals(265.0, g2.sum(), 0.0001);
	}

	@Test
	public void testMinimum() {
		assertEquals(25.0, g1.minimum(), 0.001);
		assertEquals(75.0, g2.minimum(), 0.001);
	}

	@Test
	public void testFinalScore() {
		assertEquals(50.0, g1.finalScore(), .0001);
		assertEquals(190.0, g2.finalScore(), .0001);
		
	}



}
