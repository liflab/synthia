package ca.uqac.lif.synthia.relative;

import ca.uqac.lif.synthia.sequence.Playback;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PickIfTest
{
	@Test
	public void duplicateWithIterationLimit()
	{
		Playback<Integer> values = new Playback<Integer>(Arrays.asList(1, 2, 3));
		PickIf<Integer> picker = new PickIf<Integer>(values, 5);
		Assertions.assertEquals(1, picker.pick());

		PickIf<Integer> resumed = picker.duplicate(true);
		PickIf<Integer> fresh = picker.duplicate(false);
		Assertions.assertEquals(2, resumed.pick());
		Assertions.assertEquals(1, fresh.pick());
		Assertions.assertEquals(2, picker.pick());
	}
}
