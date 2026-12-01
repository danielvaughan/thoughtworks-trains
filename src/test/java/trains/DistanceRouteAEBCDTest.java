// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:26.471Z

package trains;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DistanceRouteAEBCDTest {

    @Test
    void testDistanceOfRouteAEBCD() throws NoSuchRouteException {
        RailroadRoutes rr = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");
        List<String> route = List.of("A", "E", "B", "C", "D");
        assertEquals(22, rr.getDistance(route));
    }
}
