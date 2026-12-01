// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:19.623Z

package trains;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountTripsMaxStopsCTest {

    @Test
    public void testCountTripsMaxStopsCtoC() {
        RailroadRoutes rr = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");
        int result = rr.countRoutesWithMaxStops("C", "C", 3);
        assertEquals(2, result);
    }
}
