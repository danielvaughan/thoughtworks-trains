// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:21:27.346Z

package trains;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountRoutesMaxDistanceCCTest {

    @Test
    public void testCountRoutesMaxDistanceCC() {
        RailroadRoutes rr = new RailroadRoutes("AB5, BC4, CD8, DC8, DE6, AD5, CE2, EB3, AE7");
        int result = rr.countRoutesWithMaxDistance("C", "C", 30);
        assertEquals(7, result);
    }
}
