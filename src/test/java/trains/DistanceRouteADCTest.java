// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:27.773Z

package trains;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

public class DistanceRouteADCTest {
    private final RailroadRoutes railroadRoutes = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");

    @Test
    void testDistanceOfRouteADC() throws NoSuchRouteException {
        int distance = railroadRoutes.getDistance(List.of("A", "D", "C"));
        assertEquals(13, distance);
    }
}
