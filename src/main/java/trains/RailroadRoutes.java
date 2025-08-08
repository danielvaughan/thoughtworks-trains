// GENERATED FROM SPEC - DO NOT EDIT
// @generated with Tessl v0.14.1 from ../../../../specs/trains.md
// (spec:8ed9ffae) at 2025-08-08T14:32:43.687Z

package trains;

import java.util.*;

class NoSuchRouteException extends Exception {
    public NoSuchRouteException(String message) {
        super(message);
    }
}

public class RailroadRoutes {
    private final Map<String, Map<String, Integer>> graph = new HashMap<>();

    public RailroadRoutes(String graphStr) {
        String[] edges = graphStr.split(",");
        for (String edge : edges) {
            String e = edge.trim();
            if (e.length() < 3) continue;
            String from = e.substring(0, 1);
            String to = e.substring(1, 2);
            int distance = Integer.parseInt(e.substring(2));
            graph.computeIfAbsent(from, k -> new HashMap<>()).put(to, distance);
        }
    }

    public int getDistance(List<String> towns) throws NoSuchRouteException {
        if (towns == null || towns.size() < 2) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < towns.size() - 1; i++) {
            String from = towns.get(i);
            String to = towns.get(i + 1);
            Map<String, Integer> neighbors = graph.get(from);
            if (neighbors == null || !neighbors.containsKey(to)) {
                throw new NoSuchRouteException("NO SUCH ROUTE");
            }
            total += neighbors.get(to);
        }
        return total;
    }

    public int countRoutesWithMaxStops(String start, String end, int maxStops) {
        return dfsCountMaxStops(start, end, 0, maxStops);
    }

    private int dfsCountMaxStops(String current, String end, int stops, int maxStops) {
        int count = 0;
        if (stops > maxStops) {
            return 0;
        }
        if (stops > 0 && current.equals(end)) {
            count++;
        }
        if (stops == maxStops) {
            return count;
        }
        Map<String, Integer> neighbors = graph.get(current);
        if (neighbors != null) {
            for (String neighbor : neighbors.keySet()) {
                count += dfsCountMaxStops(neighbor, end, stops + 1, maxStops);
            }
        }
        return count;
    }

    public int countRoutesWithExactStops(String start, String end, int exactStops) {
        return dfsCountExactStops(start, end, 0, exactStops);
    }

    private int dfsCountExactStops(String current, String end, int stops, int exactStops) {
        if (stops > exactStops) {
            return 0;
        }
        int count = 0;
        if (stops == exactStops && current.equals(end)) {
            count++;
        }
        if (stops == exactStops) {
            return count;
        }
        Map<String, Integer> neighbors = graph.get(current);
        if (neighbors != null) {
            for (String neighbor : neighbors.keySet()) {
                count += dfsCountExactStops(neighbor, end, stops + 1, exactStops);
            }
        }
        return count;
    }

    public int shortestDistance(String start, String end) {
        PriorityQueue<NodeDist> pq = new PriorityQueue<>();
        pq.offer(new NodeDist(start, 0));
        Map<String, Integer> dist = new HashMap<>();
        while (!pq.isEmpty()) {
            NodeDist nd = pq.poll();
            if (nd.node.equals(end) && nd.dist > 0) {
                return nd.dist;
            }
            if (dist.containsKey(nd.node) && dist.get(nd.node) <= nd.dist) {
                continue;
            }
            dist.put(nd.node, nd.dist);
            Map<String, Integer> neighbors = graph.get(nd.node);
            if (neighbors != null) {
                for (Map.Entry<String, Integer> entry : neighbors.entrySet()) {
                    pq.offer(new NodeDist(entry.getKey(), nd.dist + entry.getValue()));
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public int countRoutesWithMaxDistance(String start, String end, int maxDistance) {
        return dfsCountMaxDistance(start, end, 0, maxDistance);
    }

    private int dfsCountMaxDistance(String current, String end, int distance, int maxDistance) {
        int count = 0;
        if (distance >= maxDistance) {
            return 0;
        }
        if (distance > 0 && current.equals(end)) {
            count++;
        }
        Map<String, Integer> neighbors = graph.get(current);
        if (neighbors != null) {
            for (Map.Entry<String, Integer> entry : neighbors.entrySet()) {
                count += dfsCountMaxDistance(entry.getKey(), end, distance + entry.getValue(), maxDistance);
            }
        }
        return count;
    }

    private static class NodeDist implements Comparable<NodeDist> {
        String node;
        int dist;

        NodeDist(String node, int dist) {
            this.node = node;
            this.dist = dist;
        }

        @Override
        public int compareTo(NodeDist other) {
            return Integer.compare(this.dist, other.dist);
        }
    }
}
