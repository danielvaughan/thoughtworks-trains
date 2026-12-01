# Railroad Routes

Provides customers with information about railroad routes, including distances, number of trips under various constraints, shortest paths, and routes within a maximum distance.

## Targets
- [@generates](../src/main/java/trains/RailroadRoutes.java)

## Capabilities

### Distance of a given route
Compute the total distance of a specified route by following the given towns in order. If the route does not exist, return "NO SUCH ROUTE".
- The distance of the route A-B-C is 9 [@test](../src/test/java/trains/DistanceRouteABCTest.java)
- The distance of the route A-D is 5 [@test](../src/test/java/trains/DistanceRouteADTest.java)
- The distance of the route A-D-C is 13 [@test](../src/test/java/trains/DistanceRouteADCTest.java)
- The distance of the route A-E-B-C-D is 22 [@test](../src/test/java/trains/DistanceRouteAEBCDTest.java)
- The distance of the route A-E-D is NO SUCH ROUTE [@test](../src/test/java/trains/DistanceRouteAEDTest.java)

### Trips with a maximum number of stops
Calculate the number of different routes between a start and end town with a maximum number of stops.
- The number of trips starting at C and ending at C with a maximum of 3 stops is 2 [@test](../src/test/java/trains/CountTripsMaxStopsCTest.java)

### Trips with an exact number of stops
Calculate the number of different routes between a start and end town with exactly a given number of stops.
- The number of trips starting at A and ending at C with exactly 4 stops is 3 [@test](../src/test/java/trains/CountTripsExactStopsACTest.java)

### Shortest route distance
Determine the length of the shortest route (in terms of distance) between two towns.
- The length of the shortest route from A to C is 9 [@test](../src/test/java/trains/ShortestRouteACTest.java)
- The length of the shortest route from B to B is 9 [@test](../src/test/java/trains/ShortestRouteBBTest.java)

### Trips with a distance less than a given value
Count the number of different routes between two towns with a total distance less than a specified value.
- The number of different routes from C to C with a distance of less than 30 is 7 [@test](../src/test/java/trains/CountRoutesMaxDistanceCCTest.java)

## API
```java { .api }
package trains;

import java.util.List;

public class RailroadRoutes {
    /**
     * Constructs the railroad graph from a comma-delimited string of routes
     * (e.g., "AB5, BC4, CD8, ...").
     */
    public RailroadRoutes(String graph);

    /**
     * Computes the total distance of the given route.
     *
     * @param towns the sequence of town names (e.g., ["A","B","C"])
     * @return the total distance
     * @throws NoSuchRouteException if the route does not exist
     */
    public int getDistance(List<String> towns);

    /**
     * Counts routes from start to end with at most maxStops stops.
     */
    public int countRoutesWithMaxStops(String start, String end, int maxStops);

    /**
     * Counts routes from start to end with exactly exactStops stops.
     */
    public int countRoutesWithExactStops(String start, String end, int exactStops);

    /**
     * Finds the length of the shortest route from start to end.
     */
    public int shortestDistance(String start, String end);

    /**
     * Counts routes from start to end with total distance less than maxDistance.
     */
    public int countRoutesWithMaxDistance(String start, String end, int maxDistance);
}
```
