package parking.pricing;

import parking.enums.SlotType;
import java.util.Map;

/**
 * Holds the per-hour pricing rates for each slot category.
 */
public class RateConfig {

    private final Map<SlotType, Double> hourlyRates;

    public RateConfig(Map<SlotType, Double> hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Fetches the per-hour charge for the given slot type.
     * Defaults to 0.0 if the type has no configured rate.
     */
    public double getRate(SlotType slotType) {
        return hourlyRates.getOrDefault(slotType, 0.0);
    }
}
