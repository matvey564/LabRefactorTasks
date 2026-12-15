package ex2;

import java.util.Properties;

public class Configuration {
	private int interval;

	private int duration;

	private int departure;

	public void load(Properties props) throws ConfigurationException {
		int newInterval = readPositiveInt(props, "interval", "monitor interval");
		int newDuration = readPositiveInt(props, "duration", "duration");
		requireMultipleOf(newDuration, newInterval, "duration");
		int newDeparture = readPositiveInt(props, "departure", "departure offset");
		requireMultipleOf(newDeparture, newInterval, "departure");

		interval = newInterval;
		duration = newDuration;
		departure = newDeparture;
	}

	public int getInterval() {
		return interval;
	}

	public int getDuration() {
		return duration;
	}

	public int getDeparture() {
		return departure;
	}

	private static int readPositiveInt(Properties props, String key, String description)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null)
			throw new ConfigurationException(description);

		int value;
		try {
			value = Integer.parseInt(valueString.trim());
		} catch (NumberFormatException e) {
			throw new ConfigurationException(key + " is not a number", e);
		}

		if (value <= 0)
			throw new ConfigurationException(key + " > 0");
		return value;
	}

	private static void requireMultipleOf(int value, int interval, String key)
			throws ConfigurationException {
		if (value % interval != 0)
			throw new ConfigurationException(key + " % interval");
	}
}
