package cop2251.spring25.week2.medina;

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Test;

public class TestAquarium {

	/* Verify that the Aquarium is created with not fish. */
	@Test
	public void tankCreation() {
		Aquarium a = new Aquarium(10, 10);
		assertEquals(0, a.getFish().size());
		assertEquals(0, a.getNumberOfFish());

		// should have no effect
		a.empty();
		assertEquals(0, a.getFish().size());
		assertEquals(0, a.getNumberOfFish());
	}

	/* Test the creation of fish */
	@Test
	public void createDanio() {
		Danio d = new Danio();
		assertEquals(12, d.getOxygenConsumption());
		assertEquals("Danio darting", d.swim());
		assertEquals(1, d.getZone());
	}

	@Test
	public void createTetra() {
		Tetra d = new Tetra();
		assertEquals(10, d.getOxygenConsumption());
		assertEquals("Tetra gliding", d.swim());
		assertEquals(2, d.getZone());

	}

	@Test
	public void createCory() {
		Cory d = new Cory();
		assertEquals(18, d.getOxygenConsumption());
		assertEquals("Cory just hanging out", d.swim());
		assertEquals(3, d.getZone());

	}

	/* Verify that fish and added to the Aquarium */
	@Test
	public void addFish() {
		Aquarium a = new Aquarium(10, 10);
		a.add(new Tetra()); // 10
		a.add(new Cory()); // 18
		a.add(new Danio()); // 12
		a.add(new Tetra()); // 10

		assertEquals(4, a.getFish().size());
		assertEquals(4, a.getNumberOfFish());
		assertTrue(a.add(new Tetra()));
	}

	/*
	 * Add your own unit tests here...
	 * 
	 * Some suggestions: test for over capacity conditions, and the other methods in
	 * the Aquarium class.
	 */
	@Test
	public void capacity() {
		Aquarium a = new Aquarium(10, 10);
		a.add(new Tetra()); // 10
		a.add(new Cory()); // 18
		a.add(new Danio()); // 12
		a.add(new Tetra()); // 10
		a.add(new Tetra()); // 10
		a.add(new Cory()); // 18
		a.add(new Danio()); // 12
		a.add(new Tetra()); // 10

		assertFalse(a.add(new Tetra()));
		assertFalse(a.add(new Cory()));
		assertFalse(a.add(new Danio()));

	}

}
