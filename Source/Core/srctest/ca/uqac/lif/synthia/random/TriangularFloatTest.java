package ca.uqac.lif.synthia.random;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TriangularFloatTest
{
	@Test
	public void boundsAndMean()
	{
		for (float mode : new float[] {-2, 1, 4})
		{
			TriangularFloat p = new TriangularFloat(-2, 4, mode).setSeed(12345);
			double sum = 0;
			for (int i = 0; i < 10000; i++)
			{
				float x = p.pick();
				Assertions.assertTrue(x >= -2 && x <= 4);
				sum += x;
			}
			Assertions.assertEquals((-2 + 4 + mode) / 3.0, sum / 10000, 0.05);
		}
	}

	@Test
	public void duplicateAndReset()
	{
		TriangularFloat p = new TriangularFloat(0, 10, 2).setSeed(42);
		Float first = p.pick();
		for (int i = 0; i < 20; i++) { p.pick(); }
		TriangularFloat copy = p.duplicate(true);
		for (int i = 0; i < 100; i++)
		{
			Assertions.assertEquals(p.pick(), copy.pick());
		}
		Assertions.assertEquals(first, p.duplicate(false).pick());
		p.reset();
		Assertions.assertEquals(first, p.pick());
	}

	@Test
	public void invalidParameters()
	{
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(2, 2, 2));
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(2, 1, 2));
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(0, 1, 2));
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(0, 1, -1));
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(0, 1, Float.NaN));
		Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangularFloat(0, Float.POSITIVE_INFINITY, 1));
	}
}
