package ca.uqac.lif.synthia.relative;

import ca.uqac.lif.synthia.random.RandomInteger;
import ca.uqac.lif.synthia.sequence.Playback;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PickSmallerComparableTest
{
	//could fail or not
	@Test
	public void property()
	{
		RandomInteger random_int = new RandomInteger(0, 100000);
		int old_value = 1000;
		PickSmallerComparable<Integer> pi_small = new PickSmallerComparable<Integer>(random_int, old_value);

		int new_value;
		for (int i = 0; i < 9; i++)
		{
			new_value = (int) pi_small.pick();
			Assertions.assertTrue(old_value > new_value);
		}
	}

	private PickSmallerComparable<Integer> makePicker()
	{
		Playback<Integer> values = new Playback<Integer>(Arrays.asList(8, 1, 4, 2, 0));
		return new PickSmallerComparable<Integer>(values, 3);
	}

	@Test
	public void duplicateWithState()
	{
		PickSmallerComparable<Integer> original = makePicker();
		Assertions.assertEquals(1, original.pick());
		PickSmallerComparable<Integer> copy = original.duplicate(true);

		Assertions.assertEquals(Arrays.asList(1, 0), original.m_rejected);
		Assertions.assertEquals(original.m_rejected, copy.m_rejected);
		Assertions.assertEquals(2, copy.pick());
		Assertions.assertEquals(Arrays.asList(1, 0), original.m_rejected);
		Assertions.assertEquals(2, original.pick());
		Assertions.assertEquals(original.pick(), copy.pick());
	}

	@Test
	public void duplicateWithoutState()
	{
		PickSmallerComparable<Integer> original = makePicker();
		original.pick();
		PickSmallerComparable<Integer> copy = original.duplicate(false);

		Assertions.assertEquals(Arrays.asList(0), copy.m_rejected);
		Assertions.assertEquals(1, copy.pick());
		Assertions.assertEquals(2, original.pick());
		original.reset();
		copy.reset();
		for (int i = 0; i < 3; i++)
		{
			Assertions.assertEquals(original.pick(), copy.pick());
		}
	}


}
