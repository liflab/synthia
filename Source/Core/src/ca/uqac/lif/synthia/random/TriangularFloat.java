/*
    Synthia, a data structure generator
    Copyright (C) 2019-2026 Laboratoire d'informatique formelle
    Université du Québec à Chicoutimi, Canada

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU Lesser General Public License as published
    by the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package ca.uqac.lif.synthia.random;

/**
 * Picks a float from a triangular distribution with a specified minimum,
 * maximum, and mode (the most likely value).
 *
 * @ingroup API
 */
public class TriangularFloat extends RandomPicker<Float>
{
	protected final double m_min;
	protected final double m_max;
	protected final double m_mode;

	/**
	 * Creates a triangular picker.
	 * @param min The lower bound
	 * @param max The upper bound, strictly greater than min
	 * @param mode The mode, between min and max inclusive
	 * @throws IllegalArgumentException If the bounds or mode are invalid
	 */
	public TriangularFloat(float min, float max, float mode)
	{
		if (!Float.isFinite(min) || !Float.isFinite(max) || !Float.isFinite(mode)
				|| min >= max || mode < min || mode > max)
		{
			throw new IllegalArgumentException("Expected finite min < max and min <= mode <= max");
		}
		m_min = min;
		m_max = max;
		m_mode = mode;
	}

	@Override
	public TriangularFloat setSeed(int seed)
	{
		super.setSeed(seed);
		return this;
	}

	@Override
	public Float pick()
	{
		double u = m_random.nextDouble();
		double width = m_max - m_min;
		double left = m_mode - m_min;
		if (u < left / width)
		{
			return (float) (m_min + Math.sqrt(u * width * left));
		}
		return (float) (m_max - Math.sqrt((1 - u) * width * (m_max - m_mode)));
	}

	@Override
	public TriangularFloat duplicate(boolean with_state)
	{
		TriangularFloat copy = new TriangularFloat((float) m_min, (float) m_max, (float) m_mode);
		copy.m_seed = m_seed;
		copy.m_random = m_random.Duplicate();
		if (!with_state)
		{
			copy.reset();
		}
		return copy;
	}
}
