// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:18.786Z

package trains;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DistanceRouteABCTest {

    @Test
    public void testDistanceABC() throws NoSuchRouteException {
        RailroadRoutes rr = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");
        int distance = rr.getDistance(Arrays.asList("A", "B", "C"));
        assertEquals(9, distance);
    }
}
