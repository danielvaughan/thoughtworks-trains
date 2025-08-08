// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:26.548Z

package trains;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountTripsExactStopsACTest {

    @Test
    public void testCountTripsExactStopsFromAtoCWith4Stops() {
        RailroadRoutes routes = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");
        int result = routes.countRoutesWithExactStops("A", "C", 4);
        assertEquals(3, result);
    }
}
