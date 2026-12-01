// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:28.605Z

package trains;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class DistanceRouteAEDTest {

    private static final String GRAPH = "AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7";

    @Test
    public void testDistanceAED() {
        RailroadRoutes rr = new RailroadRoutes(GRAPH);
        NoSuchRouteException exception = assertThrows(NoSuchRouteException.class,
            () -> rr.getDistance(List.of("A", "E", "D")));
        assertEquals("NO SUCH ROUTE", exception.getMessage());
    }
}
